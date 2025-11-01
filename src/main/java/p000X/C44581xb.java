package p000X;

/* renamed from: X.1xb */
/* loaded from: classes2.dex */
public final class C44581xb extends C46V {
    public static final String __redex_internal_original_name = "SectionTree$CalculateChangeSetRunnable";
    public int A00 = -1;
    public String A01;
    public boolean A02;
    public final InterfaceC873444p A03;
    public final /* synthetic */ C44481xR A04;

    public C44581xb(C44481xR c44481xR, InterfaceC873444p interfaceC873444p) {
        this.A04 = c44481xR;
        this.A03 = interfaceC873444p;
    }

    @Override // p000X.C46V
    public void A00() {
        synchronized (this) {
            if (this.A02) {
                int i = this.A00;
                String str = this.A01;
                this.A00 = -1;
                this.A01 = null;
                this.A02 = false;
                try {
                    C44481xR.A0K(this.A04, str, i);
                } catch (IndexOutOfBoundsException e) {
                    C44481xR c44481xR = this.A04;
                    throw C44481xR.A03(c44481xR.A03, c44481xR, e);
                }
            }
        }
    }

    public synchronized void A01() {
        if (this.A02) {
            this.A02 = false;
            this.A00 = -1;
            this.A01 = null;
            this.A03.Co1(this);
        }
    }

    public synchronized void A02(String str, int i) {
        if (!this.A02) {
            this.A02 = true;
            Throwable th = super.A00;
            if (th != null) {
                th.fillInStackTrace();
            }
            String string = "";
            InterfaceC873444p interfaceC873444p = this.A03;
            if (interfaceC873444p.Bc3()) {
                StringBuilder sbA0o = AnonymousClass001.A0o("SectionTree.CalculateChangeSetRunnable.ensurePosted - ");
                sbA0o.append(this.A04.A0C);
                sbA0o.append(" - ");
                sbA0o.append(i);
                if (str != null) {
                    sbA0o.append(" - ");
                    sbA0o.append(str);
                }
                string = sbA0o.toString();
            }
            interfaceC873444p.Chm(this, string);
            this.A00 = i;
            this.A01 = str;
        }
    }
}
