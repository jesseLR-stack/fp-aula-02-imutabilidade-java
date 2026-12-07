package exercicios;

/**
 * Representa uma pessoa com imutabilidade superficial (shallow immutability),
 * pois o campo {@code cidade} é do tipo mutável {@link Cidade}.
 *
 * @param nome nome da pessoa
 * @param cidade cidade da pessoa (mutável)
 */
public record PessoaRecordShallow(String nome, Cidade cidade) {
}
