package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.K1z */
/* loaded from: classes8.dex */
public final class C42294K1z implements InterfaceC44406KwA {
    public boolean A00;
    public final /* synthetic */ C37354Hoc A01;

    public C42294K1z(C37354Hoc c37354Hoc) {
        this.A01 = c37354Hoc;
    }

    @Override // p000X.InterfaceC44406KwA
    public void Bvy(K2O k2o, boolean z) {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        C37354Hoc c37354Hoc = this.A01;
        c37354Hoc.A02.AOo();
        c37354Hoc.A00.onPanelClosed(MinidumpReader.MODULE_FULL_SIZE, k2o);
        this.A00 = false;
    }

    @Override // p000X.InterfaceC44406KwA
    public boolean CIQ(K2O k2o) {
        this.A01.A00.onMenuOpened(MinidumpReader.MODULE_FULL_SIZE, k2o);
        return true;
    }
}
