grammar Jastra;

program :
        statement*;

statement:
        functionDeclrationStatement
        | expression
        ;

functionDeclrationStatement:
                        FUN Identifier LPAREN parameterList? RPAREN
                                 (COLON type)? block;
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
    | Number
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
INT     : 'int';
FLOAT   : 'float';
DOUBLE  : 'double';
BOOLEAN : 'bool';
STRING  : 'str';
CHAR    : 'char';
VOID    : 'void';

// Identifiers
Identifier
    : [a-zA-Z_] [a-zA-Z0-9_]*
    ;

// Numbers
Number
    : [0-9]+ ('.' [0-9]+)?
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