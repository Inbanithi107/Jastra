grammar Jastra;

program :
        statement*;

statement:
        importStatement
        | functionDeclrationStatement
        | returnStatement
        | variableDeclrationStatement
        | assignmentStatement
        | expression
        ;
importStatement:
            IMPORT Identifier (DOT Identifier)* (AS Identifier)? ;

functionDeclrationStatement:
                        FUN Identifier LPAREN parameterList? RPAREN
                                 (COLON type)? block;
returnStatement:
        RETURN (Identifier (COMMA Identifier)*)?;
variableDeclrationStatement:
        VAR Identifier EQUAL expression;
assignmentStatement:
        Identifier EQUAL expression;
parameterList
    : parameter (COMMA parameter)*;

parameter
    : Identifier COLON type;

block
    : LBRACE statement* RBRACE;

expression
    : relationalExpression
    ;

relationalExpression
    : additiveExpression ((LT | GT | LE | GE | EQ | NE) additiveExpression)*
    ;

additiveExpression
    : multiplicativeExpression ((ADD | SUB) multiplicativeExpression)*
    ;

multiplicativeExpression
    : primaryExpression ((MUL | DIV | MOD) primaryExpression)*
    ;

primaryExpression
    : Identifier
    | INTEGER_LITERAL
    | LONG_LITERAL
    | FLOAT_LITERAL
    | DOUBLE_LITERAL
    | CHAR_LITERAL
    | STRING_LITERAL
    | BOOLEAN_LITERAL
    | LPAREN expression RPAREN
    ;

type
    : (primitiveType | Identifier) (LBRACK RBRACK)*
    ;

primitiveType
    : INT
    | FLOAT
    | DOUBLE
    | BOOLEAN
    | STRING
    | CHAR
    | VOID
    ;

// =========================
// Lexer Rules
// =========================

FUN: 'fun';
VAR: 'var';
IMPORT: 'import';
AS: 'as';
RETURN: 'return';
INT     : 'int';
FLOAT   : 'float';
DOUBLE  : 'double';
BOOLEAN : 'bool';
STRING  : 'str';
CHAR    : 'char';
VOID    : 'void';
BOOLEAN_LITERAL
    : 'true' | 'false'
    ;

FLOAT_LITERAL
    : [0-9]+ '.' [0-9]+ [fF]
    ;

DOUBLE_LITERAL
    : [0-9]+ '.' [0-9]+ ([dD])?
    ;

LONG_LITERAL
    : [0-9]+ [lL]
    ;

INTEGER_LITERAL
    : [0-9]+
    ;

CHAR_LITERAL
    : '\'' ( '\\' . | ~['\\\r\n] ) '\''
    ;

STRING_LITERAL
    : '"' ( '\\' . | ~["\\\r\n] )* '"'
    ;
EQUAL   : '=';
DOT : '.';

// Identifiers
Identifier
    : [a-zA-Z_] [a-zA-Z0-9_]*
    ;

// Numbers
NUMBER
    : INTEGER_LITERAL
    | LONG_LITERAL
    | FLOAT_LITERAL
    | DOUBLE_LITERAL
    | CHAR_LITERAL
    | STRING_LITERAL
    | BOOLEAN_LITERAL
    ;

// Relational operators
LE : '<=';
GE : '>=';
EQ : '==';
NE : '!=';

LT : '<';
GT : '>';

// Arithmetic operators
ADD : '+';
SUB : '-';
MUL : '*';
DIV : '/';
MOD : '%';

// Parentheses
LPAREN : '(';
RPAREN : ')';


RBRACE: '}';
LBRACE: '{';
COLON: ':';
COMMA: ',';
LBRACK: '[';
RBRACK: ']';

// Whitespace
WS
    : [ \t\r\n]+ -> skip
    ;

// Comments
LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;