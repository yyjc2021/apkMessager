package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.FdV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32858FdV {
    public HOG A00;
    public C43961wV A01;

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(FbUserSession fbUserSession, C22487AmR c22487AmR, MigColorScheme migColorScheme, ImmutableList immutableList, List list, int i) {
        LithoView lithoView = (LithoView) this.A01.A01();
        C41681s6 c41681s6 = lithoView.A0A;
        C32018Exe c32018Exe = new C32018Exe();
        C31796EtX c31796EtX = new C31796EtX(c32018Exe, c41681s6, 0, 0);
        c31796EtX.A03 = new String[]{"colorScheme", "fbUserSession", "numberActive", "numberUnreadStories", "selectedTab", "tabSelectedListener", "tabs"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c31796EtX.A02 = bitSetA1D;
        c31796EtX.A01 = c32018Exe;
        c31796EtX.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32018Exe.A03 = fbUserSession;
        bitSetA1D.set(1);
        c32018Exe.A05 = migColorScheme;
        bitSetA1D.set(0);
        c31796EtX.A01.A00 = immutableList.isEmpty() ? 0 : immutableList.size();
        c31796EtX.A02.set(2);
        ImmutableList immutableList2 = c22487AmR.A02;
        int size = immutableList2.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (((MontageBucketPreview) immutableList2.get(i3)).A0B) {
                i2++;
            }
        }
        C32018Exe c32018Exe2 = c31796EtX.A01;
        c32018Exe2.A01 = i2;
        BitSet bitSet = c31796EtX.A02;
        bitSet.set(3);
        c32018Exe2.A02 = i;
        bitSet.set(4);
        c32018Exe2.A04 = this.A00;
        bitSet.set(5);
        c32018Exe2.A06 = list;
        bitSet.set(6);
        AbstractC88894Cm.A05(bitSet, c31796EtX.A03, 7);
        c31796EtX.A0D();
        C32018Exe c32018Exe3 = c31796EtX.A01;
        ComponentTree componentTree = lithoView.A00;
        if (componentTree != null) {
            componentTree.A0L(c32018Exe3);
            return;
        }
        ComponentTree componentTreeA00 = new AnonymousClass209(c41681s6).A00();
        componentTreeA00.A0L(c32018Exe3);
        lithoView.A12(componentTreeA00);
    }
}
