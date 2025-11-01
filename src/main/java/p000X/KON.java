package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class KON implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f2460$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;

    public KON(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, boolean z, boolean z2) {
        this.f2460$t = i;
        this.A06 = z;
        this.A04 = obj3;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj4;
        this.A05 = z2;
        this.A03 = obj5;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    @Override // p000X.InterfaceC44492KxZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Executor executorA1F;
        Runnable runnableC43143KZn;
        C40341JAk c40341JAk;
        switch (this.f2460$t) {
            case 0:
                JYZ jyz = (JYZ) obj;
                C24750yX.A0G(jyz, 0);
                C22367AkT c22367AkT = (C22367AkT) this.A04;
                InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                C45401z8 c45401z8 = (C45401z8) C273418w.A0D(c22367AkT.A01);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C18N.A1I(C45401z8.A03(c45401z8).edit(), C45401z8.A05(c45401z8).A00(AbstractC165597oP.A00(410)), true);
                List list = jyz.A00;
                if (list.isEmpty()) {
                    return;
                }
                if (this.A06) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : list) {
                        if (((C40969JZy) obj2).A0C) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    Context context = (Context) this.A00;
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        C22367AkT.A05(context, fbUserSession, ((C40969JZy) it.next()).A05);
                    }
                    return;
                }
                C40969JZy c40969JZy = (C40969JZy) AbstractC12100Xa.A0U(list);
                EnumC39826IvX enumC39826IvX = c40969JZy.A02;
                if (enumC39826IvX != EnumC39826IvX.A07) {
                    boolean z = enumC39826IvX == EnumC39826IvX.A03;
                    C53509QKu c53509QKu = new C53509QKu();
                    String str = c40969JZy.A05;
                    c53509QKu.A05 = str;
                    MediaUploadResult mediaUploadResult = new MediaUploadResult(c53509QKu);
                    String string = (c40969JZy.A03 == EnumC40013Iyc.A04 ? C6HJ.MEMU : C6HJ.IMAGINE).toString();
                    C24750yX.A0F(string);
                    Uri uriA0F = AbstractC93734aB.A0F(c40969JZy.A07);
                    String strA0B = ((C5VN) C272118f.A01(49287)).A0B(uriA0F);
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = uriA0F;
                    c5vsA00.A0D = uriA0F;
                    c5vsA00.A0R = z ? C5VO.A0I : C5VO.A0G;
                    c5vsA00.A0U = mediaUploadResult;
                    AbstractC36440HSv.A18(c5vsA00);
                    c5vsA00.A0u = string;
                    c5vsA00.A0i = c40969JZy.A08;
                    ImagineSource imagineSource = (ImagineSource) this.A02;
                    MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA00 = JDN.A00(imagineSource);
                    c5vsA00.A0t = msgrGenAiImagineIntentFeatureA00 != null ? msgrGenAiImagineIntentFeatureA00.value : null;
                    c5vsA00.A00 = c40969JZy.A00;
                    c5vsA00.A04 = c40969JZy.A01;
                    c5vsA00.A0x = strA0B;
                    c5vsA00.A1A = true;
                    c5vsA00.A0j = str;
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                    if (!this.A05) {
                        AbstractC22352AkD.A1V(this.A03, mediaResourceA0p);
                        return;
                    }
                    C148386vv c148386vv = (C148386vv) AbstractC272018e.A05(101085);
                    executorA1F = AbstractC93734aB.A1F(16436);
                    runnableC43143KZn = new RunnableC43170KaE((Context) this.A00, mediaResourceA0p, c148386vv, c40969JZy, imagineSource, string, strA0B, (Function1) this.A03, z);
                    break;
                }
            case 1:
                JAH jah = (JAH) obj;
                C24750yX.A0G(jah, 0);
                if (this.A06) {
                    C22367AkT.A05((Context) this.A00, (FbUserSession) this.A02, jah.A00.A04);
                    return;
                }
                C40353JAw c40353JAw = jah.A00;
                Uri uriA0F2 = AbstractC93734aB.A0F(c40353JAw.A05);
                C5VS c5vsA002 = C5VS.A00();
                c5vsA002.A0G = uriA0F2;
                c5vsA002.A02();
                c5vsA002.A0i = c40353JAw.A07;
                c5vsA002.A0j = c40353JAw.A04;
                AbstractC36440HSv.A18(c5vsA002);
                InterfaceC09800Mt[] interfaceC09800MtArr2 = C22367AkT.A09;
                CKZ ckz = (CKZ) this.A01;
                MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA002 = JDN.A00(AbstractC40477JFw.A00(ckz));
                String str2 = null;
                c5vsA002.A0t = msgrGenAiImagineIntentFeatureA002 != null ? msgrGenAiImagineIntentFeatureA002.value : null;
                MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vsA002);
                List list2 = (List) jah.A03.get(EnumC39904Iwn.A08);
                if (list2 != null && (c40341JAk = (C40341JAk) AbstractC12100Xa.A0a(list2, 0)) != null) {
                    str2 = c40341JAk.A06;
                }
                if (!this.A05) {
                    ((Function2) this.A03).invoke(mediaResourceA0p2, str2);
                    return;
                }
                C148386vv c148386vv2 = (C148386vv) AbstractC272018e.A05(101085);
                executorA1F = AbstractC93734aB.A1F(16436);
                runnableC43143KZn = new RunnableC43143KZn((Context) this.A00, mediaResourceA0p2, ckz, c148386vv2, c40353JAw, str2, (Function2) this.A03);
                break;
            default:
                return;
        }
        executorA1F.execute(runnableC43143KZn);
    }
}
