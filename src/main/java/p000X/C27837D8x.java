package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.D8x */
/* loaded from: classes6.dex */
public final class C27837D8x {
    public static final C27837D8x A00 = new C27837D8x();

    public static final C22571Anq A00(List list) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaResource mediaResource = (MediaResource) it.next();
            boolean zA1W = C18O.A1W(mediaResource.A0R, C5VO.A0I);
            Uri uri = mediaResource.A0F;
            if (uri == null) {
                uri = mediaResource.A0G;
            }
            String strA0s = AbstractC93744aC.A0s(uri);
            Uri uri2 = mediaResource.A0G;
            Long lValueOf = Long.valueOf(mediaResource.A08);
            if (!zA1W) {
                lValueOf = null;
            }
            C24750yX.A0G(uri2, 3);
            BQA bqa = new BQA();
            bqa.A03 = strA0s;
            bqa.A01 = uri;
            bqa.A00 = uri2;
            bqa.A02 = lValueOf;
            bqa.A04 = zA1W;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bqa);
        }
        return new C22571Anq((List) arrayListA1R, 24);
    }

    public final C24306Bdf A01(List list, Function1 function1, Function1 function12) {
        C18P.A1I(function1, function12);
        C22571Anq c22571AnqA00 = A00(list);
        C24306Bdf c24306Bdf = new C24306Bdf();
        c24306Bdf.A00 = c22571AnqA00;
        c24306Bdf.A01 = function1;
        c24306Bdf.A02 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24306Bdf;
    }

    public final C24157BbG A02(List list, Function0 function0) {
        C24750yX.A0G(function0, 1);
        C22571Anq c22571AnqA00 = A00(list);
        C24157BbG c24157BbG = new C24157BbG();
        c24157BbG.A00 = c22571AnqA00;
        c24157BbG.A01 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24157BbG;
    }
}
