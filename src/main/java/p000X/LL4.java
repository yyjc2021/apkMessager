package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LL4 extends LKe {
    public final LFa domError;

    /* JADX WARN: Illegal instructions before constructor call */
    public LL4(LFa lFa, CharSequence charSequence) {
        String strA0Z = AbstractC10760Rg.A0Z("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", lFa.A00);
        C24750yX.A0G(strA0Z, 1);
        super(strA0Z, charSequence);
        ((LKe) this).type = strA0Z;
        if (strA0Z.length() <= 0) {
            throw AnonymousClass001.A0L("type must not be empty");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.domError = lFa;
    }
}
