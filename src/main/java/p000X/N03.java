package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class N03 {
    public InterfaceC163427kR A00;
    public Object A01;
    public Map A02;
    public Map A03;

    static {
        C101804pE.A00("WorkTimer");
    }

    public void A00(final C103674t1 id) {
        synchronized (this.A01) {
            if (((O6S) this.A03.remove(id)) != null) {
                C101804pE.A01();
                this.A02.remove(id);
            }
        }
    }
}
