package exercicios;

/**
 * Representa uma pessoa com imutabilidade profunda (deep immutability),
 * pois todos os seus campos são imutáveis.
 *
 * @param nome nome da pessoa
 * @param cidade cidade da pessoa (imutável)
 */
public record PessoaRecord(String nome, CidadeRecord cidade) {
}
