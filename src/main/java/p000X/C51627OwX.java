package p000X;

/* renamed from: X.OwX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51627OwX extends OGP {
    public static final String __redex_internal_original_name = "MapView$3";
    public final /* synthetic */ AbstractC51389OsH A00;

    public C51627OwX(AbstractC51389OsH abstractC51389OsH) {
        this.A00 = abstractC51389OsH;
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        AbstractC51389OsH abstractC51389OsH = this.A00;
        double d = AbstractC51389OsH.A0p;
        if (abstractC51389OsH.A0c == null) {
            return;
        }
        while (true) {
            QN9 qn9 = (QN9) abstractC51389OsH.A0c.poll();
            if (qn9 == null) {
                abstractC51389OsH.A0c = null;
                return;
            }
            qn9.A00(abstractC51389OsH.A0T);
        }
    }
}
