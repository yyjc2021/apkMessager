package p000X;

import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class A1B {
    public C137476cL A00;
    public ThreadKey A01;
    public Function1 A02;
    public boolean A03;
    public boolean A04;
    public final C273418w A05 = C273318u.A00(82631);
    public final List A06 = AnonymousClass001.A0t();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [X.3l7, com.facebook.common.util.TriState] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.facebook.common.util.TriState, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.facebook.common.util.TriState, java.lang.String] */
    public static final void A00(A1B a1b, List list) {
        TriState triState;
        Uri uriA04;
        Uri uriA042;
        String str;
        if (a1b.A04) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BSQ bsq = (BSQ) it.next();
                C2L6 c2l6A0v = AbstractC93734aB.A0v();
                c2l6A0v.A0r("sticker_id", bsq.A01);
                c2l6A0v.A0r("sticker_pack_id", bsq.A02);
                c2l6A0v.A0r("sticker_static_uri", bsq.A04);
                c2l6A0v.A0r("sticker_animated_uri", bsq.A00);
                arrayListA0t.add(c2l6A0v);
            }
            ThreadKey threadKey = a1b.A01;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                C137476cL c137476cL = a1b.A00;
                if (c137476cL != null) {
                    ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayListA0t);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it2 = immutableListA00.iterator();
                    while (it2.hasNext()) {
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it2.next();
                        C8Y3 c8y3 = new C8Y3();
                        c8y3.A0B = "";
                        c8y3.A07 = null;
                        c8y3.A03 = C8Y4.DEFAULT_QUICK_REPLY;
                        c8y3.A02 = C8Y2.STICKER;
                        c8y3.A04 = threadKey;
                        c8y3.A06 = abstractC38141kx;
                        arrayListA0t2.add(new QuickReplyItem(c8y3));
                    }
                    if (!immutableListA00.isEmpty()) {
                        C8Y3 c8y32 = new C8Y3();
                        c8y32.A0B = "";
                        c8y32.A07 = null;
                        c8y32.A03 = C8Y4.DEFAULT_QUICK_REPLY;
                        c8y32.A02 = C8Y2.ADD_STICKER;
                        c8y32.A04 = threadKey;
                        arrayListA0t2.add(new QuickReplyItem(c8y32));
                    }
                    c137476cL.A01(new C137466cK(threadKey, AbstractC07670Bu.A00(arrayListA0t2)));
                    return;
                }
                str = "quickReplyDataLoadListener";
            }
        } else {
            Function1 function1 = a1b.A02;
            if (function1 != null) {
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    BSQ bsq2 = (BSQ) obj;
                    C143476nB c143476nB = new C143476nB();
                    String str2 = bsq2.A01;
                    C24750yX.A0G(str2, 0);
                    c143476nB.A0D = str2;
                    String str3 = bsq2.A02;
                    C24750yX.A0G(str3, 0);
                    c143476nB.A0F = str3;
                    String str4 = bsq2.A04;
                    C24750yX.A0G(str4, 0);
                    try {
                        triState = 0;
                        triState = 0;
                        triState = 0;
                        uriA04 = C0C4.A04(str4);
                    } catch (SecurityException unused) {
                    }
                    if (uriA04 == null) {
                        uriA04 = Uri.EMPTY;
                        triState = triState;
                    }
                    c143476nB.A08 = uriA04;
                    String str5 = bsq2.A00;
                    C24750yX.A0G(str5, 0);
                    try {
                        uriA042 = C0C4.A04(str5);
                    } catch (SecurityException unused2) {
                    }
                    if (uriA042 == null) {
                        uriA042 = Uri.EMPTY;
                    }
                    c143476nB.A01 = uriA042;
                    ?? r13 = triState;
                    ?? r15 = triState;
                    c143476nB.A03(AbstractC1718680i.A01(triState, triState, triState, triState, r13, triState, r15));
                    arrayListA0t3.add(new C194929Hh(c143476nB.A00(), triState, C9YZ.A07, r13, "", r15, triState, triState, triState, 952, i));
                    i = i2;
                }
                if (!arrayListA0t3.isEmpty()) {
                    arrayListA0t3.add(new C194929Hh(null, null, C9YZ.A03, null, "", null, null, null, null, 952, arrayListA0t3.size()));
                }
                function1.invoke(new BTR(arrayListA0t3, 2));
                return;
            }
            str = "threadViewStickerListRenderer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
