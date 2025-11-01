package p000X;

/* loaded from: classes9.dex */
public abstract class MME extends Exception {
    public final CharSequence errorMessage;
    public final String type;

    public MME(String str, CharSequence charSequence) {
        super(AbstractC93754aD.A0s(charSequence));
        this.type = str;
        this.errorMessage = charSequence;
    }
}
