package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.1My */
/* loaded from: classes2.dex */
public final class C30271My {
    public long A00;
    public long A01;
    public C30281Mz A02;
    public OperationResult A03;
    public ImmutableList A04;
    public List A05 = new ArrayList();
    public boolean A06 = false;
    public final long A07;
    public final C30251Mw A08;
    public final C30261Mx A09;

    public C30271My(C30251Mw c30251Mw, C30261Mx c30261Mx, LinkedList linkedList, int i, long j) {
        this.A08 = c30251Mw;
        this.A09 = c30261Mx;
        this.A07 = j;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int iMax = i >= 0 ? Math.max(linkedList.size() - Math.min(i, 5), 0) : 0; iMax < linkedList.size(); iMax++) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(((C30251Mw) linkedList.get(iMax)).A05);
            sbA0k.append("-");
            builder.add((Object) AnonymousClass001.A0b(((C30251Mw) linkedList.get(iMax)).A03, sbA0k));
        }
        this.A04 = builder.build();
    }
}
