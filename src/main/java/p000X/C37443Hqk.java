package p000X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqk */
/* loaded from: classes8.dex */
public final class C37443Hqk extends C0X8 {
    public final C41910JrZ A00;
    public final EnumC131566Hd A01;
    public final List A02;
    public final WeakHashMap A03;
    public final /* synthetic */ C41977Jt8 A04;

    public C37443Hqk(C0X0 c0x0, C41910JrZ c41910JrZ, C41977Jt8 c41977Jt8, EnumC131566Hd enumC131566Hd, List list) {
        this.A04 = c41977Jt8;
        ((C0X8) this).A00 = null;
        super.A04 = AnonymousClass001.A0t();
        super.A03 = AnonymousClass001.A0t();
        ((C0X8) this).A01 = null;
        super.A02 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = new WeakHashMap();
        this.A02 = list;
        this.A00 = c41910JrZ;
        this.A01 = enumC131566Hd;
    }

    public static C62082rd A00(C37443Hqk c37443Hqk, int i) {
        C62082rd c62082rdA04 = c37443Hqk.A00.A04(EnumC131566Hd.A03, (C6HZ) c37443Hqk.A02.get(i));
        if (c62082rdA04 != null) {
            WeakHashMap weakHashMap = c37443Hqk.A03;
            if (weakHashMap.containsKey(c62082rdA04) && AnonymousClass001.A1U(weakHashMap.get(c62082rdA04))) {
                return c62082rdA04;
            }
        }
        return null;
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A02.size();
    }

    @Override // p000X.C0X8, p000X.C0X5
    public final Object A0F(ViewGroup viewGroup, int i) {
        Object objA0F = super.A0F(viewGroup, i);
        AbstractC93734aB.A1U(objA0F, this.A03, true);
        return objA0F;
    }

    @Override // p000X.C0X8
    public final Fragment A0J(int i) {
        List list = this.A02;
        Preconditions.checkElementIndex(i, list.size());
        C6HZ c6hz = (C6HZ) list.get(i);
        C62082rd c62082rdA04 = this.A00.A04(c6hz == C6HZ.A04 ? this.A01 : EnumC131566Hd.A03, c6hz);
        C41977Jt8.A01(c62082rdA04, this.A04);
        return c62082rdA04;
    }
}
