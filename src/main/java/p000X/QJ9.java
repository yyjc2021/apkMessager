package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QJ9 {
    public final C52615PqM A00;
    public final Object A01;
    public final Object A02;

    public QJ9(EnumC52207Pfw keyType, EnumC52207Pfw defaultKey, Object valueType, Object defaultValue) {
        C52615PqM c52615PqM = new C52615PqM();
        c52615PqM.A00 = keyType;
        c52615PqM.A02 = valueType;
        c52615PqM.A01 = defaultKey;
        c52615PqM.A03 = defaultValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c52615PqM;
        this.A01 = valueType;
        this.A02 = defaultValue;
    }
}
