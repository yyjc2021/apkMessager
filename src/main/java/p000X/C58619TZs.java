package p000X;

import androidx.compose.runtime.MutableState;

/* renamed from: X.TZs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58619TZs implements U7V {
    public long A00;
    public U7F A01;
    public TYE A02;
    public Object A03;
    public Object A04;
    public boolean A05;
    public boolean A06;
    public final InterfaceC60042U5c A07;
    public final MutableState A08;
    public final /* synthetic */ C57258Sjq A09;

    public C58619TZs(U7F u7f, C57258Sjq c57258Sjq, InterfaceC60042U5c interfaceC60042U5c, Object obj, Object obj2) {
        this.A09 = c57258Sjq;
        this.A03 = obj;
        this.A04 = obj2;
        this.A07 = interfaceC60042U5c;
        this.A08 = AbstractC58634Ta7.A03(obj);
        this.A01 = u7f;
        this.A02 = new TYE(u7f, null, interfaceC60042U5c, this.A03, this.A04);
    }

    @Override // p000X.U7V
    public Object getValue() {
        return this.A08.getValue();
    }
}
