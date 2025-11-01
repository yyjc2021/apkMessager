package p000X;

import com.facebook.fbtrace.FbTraceNode;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import org.apache.http.Header;

/* renamed from: X.40i */
/* loaded from: classes3.dex */
public final class C863740i {
    public RequestPriority A01;
    public InterfaceC75683dS A02;
    public C65532xw A03;
    public C4M1 A04;
    public ImmutableList A05;
    public String A07;
    public Integer A06 = C0RG.A00;
    public FbTraceNode A00 = FbTraceNode.A03;
    public boolean A08 = true;

    public void A00(ImmutableList immutableList) {
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                Preconditions.checkArgument("X-".equalsIgnoreCase(((Header) it.next()).getName().substring(0, 2)));
            }
        }
        this.A05 = immutableList;
    }

    public void A01(Integer num) {
        this.A06 = num;
    }
}
