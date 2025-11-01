package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AmA */
/* loaded from: classes6.dex */
public final class C22470AmA {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(EnumC26024CNy enumC26024CNy, EnumC26018CNs enumC26018CNs, ThreadKey threadKey, C22470AmA c22470AmA, String str, int i, long j) {
        A02(enumC26024CNy, enumC26018CNs, threadKey, c22470AmA, str, "button_add", null, null, 0, i, j);
    }

    public static final void A01(EnumC26024CNy enumC26024CNy, EnumC26018CNs enumC26018CNs, ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2) {
        A02(enumC26024CNy, enumC26018CNs, threadKey, c22470AmA, str, str2, null, null, 0, 0, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(EnumC26024CNy enumC26024CNy, EnumC26018CNs enumC26018CNs, ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, List list, List list2, int i, int i2, long j) {
        EnumC77263iL enumC77263iL;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c22470AmA.A00), C18M.A00(1750));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("thread_id", AbstractC22356AkH.A0k(threadKey));
            C2M9 c2m9 = threadKey.A06;
            if (c2m9 != null) {
                switch (c2m9.ordinal()) {
                    case 0:
                        enumC77263iL = EnumC77263iL.A0G;
                        break;
                    case 1:
                        enumC77263iL = EnumC77263iL.A0C;
                        break;
                    case 12:
                        enumC77263iL = EnumC77263iL.A03;
                        break;
                    case 13:
                        enumC77263iL = EnumC77263iL.A02;
                        break;
                    case 16:
                        enumC77263iL = EnumC77263iL.A05;
                        break;
                    case 20:
                        enumC77263iL = EnumC77263iL.A08;
                        break;
                    case 23:
                        enumC77263iL = EnumC77263iL.A0E;
                        break;
                    default:
                        enumC77263iL = EnumC77263iL.A0L;
                        break;
                }
            }
            AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
            c62112rgA0A.A6X("album_id", Long.valueOf(j));
            c62112rgA0A.A5q(enumC26018CNs, "entry_point");
            c62112rgA0A.A7f("ui_event", str);
            c62112rgA0A.A7f("ui_target", str2);
            c62112rgA0A.A5q(enumC26024CNy, "component");
            c62112rgA0A.A6X("album_index", C18N.A0l(i));
            c62112rgA0A.A7u("contribution_ids", list);
            c62112rgA0A.A7u("contribution_indices", list2);
            c62112rgA0A.A6X("n_items", C18N.A0l(i2));
            c62112rgA0A.Beo();
        }
    }

    public static final void A03(EnumC26024CNy enumC26024CNy, EnumC26018CNs enumC26018CNs, ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, List list, List list2, long j) {
        A02(enumC26024CNy, enumC26018CNs, threadKey, c22470AmA, str, str2, list, list2, 0, 0, j);
    }

    public static final void A04(EnumC26024CNy enumC26024CNy, ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, long j) {
        A02(enumC26024CNy, EnumC26018CNs.NONE, threadKey, c22470AmA, str, str2, null, null, 0, 0, j);
    }

    @NeverInline
    public static final void A05(EnumC26024CNy enumC26024CNy, ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, List list, long j) {
        A03(enumC26024CNy, EnumC26018CNs.ALBUM_VIEWER, threadKey, c22470AmA, str2, str, list, null, j);
    }

    public static final void A06(EnumC26024CNy enumC26024CNy, ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, List list, long j) {
        A03(enumC26024CNy, EnumC26018CNs.ALBUM_VIEWER, threadKey, c22470AmA, str2, str, list, null, j);
    }

    public static final void A07(ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, int i, long j, boolean z) {
        A03(z ? EnumC26024CNy.ALL_ALBUMS_LIST : EnumC26024CNy.RECENT_ALBUMS_LIST, EnumC26018CNs.THREAD_GALLERY, threadKey, c22470AmA, str, str2, null, AbstractC22360AkL.A0u(i), j);
    }

    public static final void A08(ThreadKey threadKey, C22470AmA c22470AmA, String str, String str2, long j) {
        A03(EnumC26024CNy.XMA, EnumC26018CNs.XMA, threadKey, c22470AmA, str, str2, null, null, j);
    }

    @NeverInline
    public final void A09(ThreadKey threadKey, long j) {
        C24750yX.A0G(threadKey, 0);
        A03(EnumC26024CNy.ADMIN_MESSAGE, EnumC26018CNs.ADMIN_MESSAGE, threadKey, this, "click", "button_add", null, null, j);
    }

    @NeverInline
    public final void A0A(ThreadKey threadKey, long j) {
        C24750yX.A0G(threadKey, 0);
        A03(EnumC26024CNy.ADMIN_MESSAGE, EnumC26018CNs.ADMIN_MESSAGE, threadKey, this, "click", "menu_option_edit", null, null, j);
    }

    public final void A0B(ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 1);
        A00(EnumC26024CNy.valueOf(str), EnumC26018CNs.MEDIA_VIEWER, threadKey, this, "impression", 0, 0L);
    }
}
