package p000X;

/* renamed from: X.OwZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51629OwZ extends OGP {
    public static final String __redex_internal_original_name = "GestureDetector$2";
    public final /* synthetic */ C52731PsP A00;

    public C51629OwZ(C52731PsP c52731PsP) {
        this.A00 = c52731PsP;
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        C52731PsP c52731PsP = this.A00;
        c52731PsP.A0W = false;
        AbstractC51389OsH abstractC51389OsH = (AbstractC51389OsH) c52731PsP.A0O;
        abstractC51389OsH.A0a.Cv4("gesture_single_long_tap");
        AbstractC51389OsH.A07(abstractC51389OsH);
    }
}
