package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.1gz */
/* loaded from: classes2.dex */
public final class C36001gz {
    public final C0M4 A01;
    public final C0M4 A00 = new C271818c(16406);
    public final C0M4 A02 = new C271918d(66044);
    public final C0M4 A04 = new C271818c(68262);
    public final Map A03 = Collections.synchronizedMap(new C06A(0));

    public C36001gz(FbUserSession fbUserSession) {
        Integer num = C1C7.A00;
        this.A01 = new C29931Lm(fbUserSession, 67889);
    }

    public static C36601i2 A00(C36001gz c36001gz, EnumC36231hP enumC36231hP) {
        C0M4 c0m4 = c36001gz.A01;
        C36601i2 c36601i2 = (C36601i2) ((C36241hQ) c0m4.get()).A01.get(enumC36231hP);
        if (c36601i2 != null && !c36601i2.A01.isEmpty()) {
            return c36601i2;
        }
        C61652qu c61652quA00 = ((C36621i4) c36001gz.A02.get()).A00(enumC36231hP);
        C36601i2 c36601i22 = new C36601i2(enumC36231hP, (ImmutableList) c61652quA00.A00, c61652quA00.A01);
        ((C36241hQ) c0m4.get()).A01.put(c36601i22.A00, c36601i22);
        return c36601i22;
    }

    public static EnumC36231hP A01(C36001gz c36001gz) {
        C31991Xn c31991Xn = (C31991Xn) c36001gz.A04.get();
        return ((((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009615036272L) || !((C31951Xi) C273418w.A0D(c31991Xn.A01)).A07()) && ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009614577517L)) ? EnumC36231hP.A0B : EnumC36231hP.A07;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableMap A02(EnumC36231hP enumC36231hP) {
        C36601i2 c36601i2A00 = A00(this, enumC36231hP);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        ImmutableList immutableList = c36601i2A00.A01;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            C4LD c4ld = (C4LD) immutableList.get(i);
            builder.put(c4ld.A04, Float.valueOf(c4ld.A00));
        }
        return builder.build();
    }

    public ListenableFuture A03(int i) {
        return ((AnonymousClass469) this.A00.get()).submit(new Callable() { // from class: X.1hA
            public final /* synthetic */ int A00;

            public CallableC36101hA(int i2) {
                i = i2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                C36001gz c36001gz = this.A01;
                int i2 = i;
                C02M.A05("MessagingContactRankingScoreAccessor.getTopCloseConnections", -1482327147);
                try {
                    ImmutableList immutableList = C36001gz.A00(c36001gz, C36001gz.A01(c36001gz)).A01;
                    int size = immutableList.size();
                    if (i2 > 0) {
                        size = Math.min(i2, size);
                    }
                    ArrayList arrayList = new ArrayList(size);
                    for (int i3 = 0; i3 < size; i3++) {
                        arrayList.add(((C38261l9) immutableList.get(i3)).A04);
                    }
                    C02M.A00(260035779);
                    return arrayList;
                } catch (Throwable th) {
                    C02M.A00(1688648196);
                    throw th;
                }
            }
        });
    }

    public ListenableFuture A04(EnumC36231hP enumC36231hP, boolean z) {
        Map map = this.A03;
        return map.containsKey(enumC36231hP) ? C1E6.A09(map.get(enumC36231hP)) : ((AnonymousClass469) this.A00.get()).submit(new Callable() { // from class: X.2Qu
            public final /* synthetic */ EnumC36231hP A01;
            public final /* synthetic */ boolean A02;

            public CallableC51712Qu(EnumC36231hP enumC36231hP2, boolean z2) {
                enumC36231hP = enumC36231hP2;
                z = z2;
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                C36001gz c36001gz = this.A00;
                EnumC36231hP enumC36231hP2 = enumC36231hP;
                ImmutableMap immutableMapA02 = c36001gz.A02(enumC36231hP2);
                if (z) {
                    c36001gz.A03.put(enumC36231hP2, immutableMapA02);
                }
                return immutableMapA02;
            }
        });
    }
}
