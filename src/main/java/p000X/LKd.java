package p000X;

/* loaded from: classes9.dex */
public final class LKd extends MMD {
    public final String type;

    public LKd(String str, CharSequence charSequence) {
        super(str, charSequence);
        this.type = str;
        if (str.length() <= 0) {
            throw AnonymousClass001.A0L("type must not be empty");
        }
    }
}
