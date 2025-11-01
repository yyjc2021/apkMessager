package p000X;

import android.net.Uri;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KOO implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f2461$t;
    public final Object A00;
    public final Object A01;

    public KOO(ImagineSource imagineSource, Function1 function1, int i) {
        this.f2461$t = i;
        if (i != 0) {
            this.A00 = imagineSource;
            this.A01 = function1;
        } else {
            this.A01 = imagineSource;
            this.A00 = function1;
        }
    }

    public void A00(JAH jah) {
        C24750yX.A0G(jah, 0);
        C39646Isa c39646Isa = (C39646Isa) this.A01;
        if (AbstractC36435HSq.A19(c39646Isa.A09).A00 == EnumC77263iL.A01) {
            ((Function1) this.A00).invoke(AbstractC41136Jcl.A00(jah.A00));
            return;
        }
        ImagineCanvasImage imagineCanvasImageA01 = AbstractC41136Jcl.A01(AbstractC41136Jcl.A00(jah.A00), true);
        Map map = jah.A03;
        LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(AbstractC40496JGp.A00((C40341JAk) it.next()));
            }
            linkedHashMapA10.put(key, arrayListA1R);
        }
        c39646Isa.A0K(new C25875CHv(new C42816KMn(C24750yX.A07(imagineCanvasImageA01), TSj.A03(linkedHashMapA10))));
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
        switch (this.f2461$t) {
            case 5:
                ((C39646Isa) this.A01).A0K(new C39594Irk(th));
                break;
            case 6:
                ((C39645IsZ) this.A01).A0K(new C39594Irk(th));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f7  */
    @Override // p000X.InterfaceC44492KxZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        List list;
        MediaResource mediaResourceA0p;
        Object obj2;
        List list2;
        switch (this.f2461$t) {
            case 0:
                InterfaceC44172KsG interfaceC44172KsG = (InterfaceC44172KsG) obj;
                C24750yX.A0G(interfaceC44172KsG, 0);
                if (interfaceC44172KsG instanceof C42816KMn) {
                    list = ((C42816KMn) interfaceC44172KsG).A00;
                } else if (!(interfaceC44172KsG instanceof C42815KMm)) {
                    return;
                } else {
                    list = ((C42815KMm) interfaceC44172KsG).A00;
                }
                ImagineCanvasImage imagineCanvasImage = (ImagineCanvasImage) AbstractC12100Xa.A0U(list);
                EnumC39826IvX enumC39826IvX = imagineCanvasImage.A02;
                if (enumC39826IvX != EnumC39826IvX.A07) {
                    boolean z = enumC39826IvX == EnumC39826IvX.A03;
                    C53509QKu c53509QKu = new C53509QKu();
                    String str = imagineCanvasImage.A04;
                    c53509QKu.A05 = str;
                    MediaUploadResult mediaUploadResult = new MediaUploadResult(c53509QKu);
                    String string = (imagineCanvasImage.A03 == EnumC40013Iyc.A04 ? C6HJ.MEMU : C6HJ.IMAGINE).toString();
                    C24750yX.A0F(string);
                    Uri uriA0F = AbstractC93734aB.A0F(imagineCanvasImage.A06);
                    String strA0B = ((C5VN) C272118f.A01(49287)).A0B(uriA0F);
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = uriA0F;
                    c5vsA00.A0D = uriA0F;
                    c5vsA00.A0R = z ? C5VO.A0I : C5VO.A0G;
                    c5vsA00.A0U = mediaUploadResult;
                    AbstractC36440HSv.A18(c5vsA00);
                    c5vsA00.A0u = string;
                    c5vsA00.A0i = imagineCanvasImage.A07;
                    InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                    MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA00 = JDN.A00((ImagineSource) this.A01);
                    c5vsA00.A0t = msgrGenAiImagineIntentFeatureA00 != null ? msgrGenAiImagineIntentFeatureA00.value : null;
                    c5vsA00.A00 = imagineCanvasImage.A00;
                    c5vsA00.A04 = imagineCanvasImage.A01;
                    c5vsA00.A0x = strA0B;
                    c5vsA00.A1A = true;
                    c5vsA00.A0j = str;
                    mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                    obj2 = this.A00;
                    break;
                }
            case 1:
                InterfaceC44172KsG interfaceC44172KsG2 = (InterfaceC44172KsG) obj;
                C24750yX.A0G(interfaceC44172KsG2, 0);
                if (interfaceC44172KsG2 instanceof C42816KMn) {
                    list2 = ((C42816KMn) interfaceC44172KsG2).A00;
                } else if (!(interfaceC44172KsG2 instanceof C42815KMm)) {
                    return;
                } else {
                    list2 = ((C42815KMm) interfaceC44172KsG2).A00;
                }
                ImagineCanvasImage imagineCanvasImage2 = (ImagineCanvasImage) AbstractC12100Xa.A0U(list2);
                EnumC39826IvX enumC39826IvX2 = imagineCanvasImage2.A02;
                if (enumC39826IvX2 != EnumC39826IvX.A07) {
                    boolean z2 = enumC39826IvX2 == EnumC39826IvX.A03;
                    C53509QKu c53509QKu2 = new C53509QKu();
                    String str2 = imagineCanvasImage2.A04;
                    c53509QKu2.A05 = str2;
                    MediaUploadResult mediaUploadResult2 = new MediaUploadResult(c53509QKu2);
                    String string2 = (imagineCanvasImage2.A03 == EnumC40013Iyc.A04 ? C6HJ.MEMU : C6HJ.IMAGINE).toString();
                    C24750yX.A0F(string2);
                    Uri uriA0F2 = AbstractC93734aB.A0F(imagineCanvasImage2.A06);
                    String strA0B2 = ((C5VN) C272118f.A01(49287)).A0B(uriA0F2);
                    C5VS c5vsA002 = C5VS.A00();
                    c5vsA002.A0G = uriA0F2;
                    c5vsA002.A0D = uriA0F2;
                    c5vsA002.A0R = z2 ? C5VO.A0I : C5VO.A0G;
                    c5vsA002.A0U = mediaUploadResult2;
                    AbstractC36440HSv.A18(c5vsA002);
                    c5vsA002.A0u = string2;
                    c5vsA002.A0i = imagineCanvasImage2.A07;
                    InterfaceC09800Mt[] interfaceC09800MtArr2 = C22367AkT.A09;
                    MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA002 = JDN.A00((ImagineSource) this.A00);
                    c5vsA002.A0t = msgrGenAiImagineIntentFeatureA002 != null ? msgrGenAiImagineIntentFeatureA002.value : null;
                    c5vsA002.A00 = imagineCanvasImage2.A00;
                    c5vsA002.A04 = imagineCanvasImage2.A01;
                    c5vsA002.A0x = strA0B2;
                    c5vsA002.A1A = true;
                    c5vsA002.A0j = str2;
                    mediaResourceA0p = AbstractC93734aB.A0p(c5vsA002);
                    obj2 = this.A01;
                    break;
                }
            case 2:
                C42702KHu.A01((C42702KHu) this.A01, (OnPSIQueryResultShared) this.A00);
                return;
            case 3:
                J93 j93 = (J93) obj;
                C24750yX.A0G(j93, 0);
                ((C39588Ire) this.A01).A03.invoke();
                C4H5 c4h5 = (C4H5) this.A00;
                String str3 = j93.A00;
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = str3;
                c4h5.ARf(AbstractC1519979g.A00(c113905Vz, C5QV.A0q.toString(), AbstractC93724aA.A00(1383)));
                return;
            case 4:
                InterfaceC44172KsG interfaceC44172KsG3 = (InterfaceC44172KsG) obj;
                C24750yX.A0G(interfaceC44172KsG3, 0);
                if (interfaceC44172KsG3 instanceof C42816KMn) {
                    List list3 = ((C42816KMn) interfaceC44172KsG3).A00;
                    if (list3.size() != 1) {
                        throw C18O.A0V("Expected 1 media, got ", list3.size());
                    }
                    ImagineCanvasImage imagineCanvasImage3 = (ImagineCanvasImage) AbstractC12100Xa.A0V(list3);
                    if (imagineCanvasImage3 != null) {
                        C39588Ire c39588Ire = (C39588Ire) this.A01;
                        C4H5 c4h52 = (C4H5) this.A00;
                        c39588Ire.A03.invoke();
                        AbstractC26432CdN.A00(c4h52, imagineCanvasImage3.A06);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                A00((JAH) obj);
                return;
            case 6:
                JAH jah = (JAH) obj;
                C24750yX.A0G(jah, 0);
                C39645IsZ c39645IsZ = (C39645IsZ) this.A01;
                if (AbstractC36435HSq.A19(c39645IsZ.A08).A00 == EnumC77263iL.A01) {
                    ((Function1) this.A00).invoke(AbstractC41136Jcl.A00(jah.A00));
                    return;
                }
                ImagineCanvasImage imagineCanvasImageA01 = AbstractC41136Jcl.A01(AbstractC41136Jcl.A00(jah.A00), true);
                Map map = jah.A03;
                LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entry = (Map.Entry) itA12.next();
                    Object key = entry.getKey();
                    List list4 = (List) entry.getValue();
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list4);
                    Iterator it = list4.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(AbstractC40496JGp.A00((C40341JAk) it.next()));
                    }
                    linkedHashMapA10.put(key, arrayListA1R);
                }
                c39645IsZ.A0K(new C25875CHv(new C42816KMn(C24750yX.A07(imagineCanvasImageA01), TSj.A03(linkedHashMapA10))));
                return;
            default:
                return;
        }
        AbstractC22352AkD.A1V(obj2, mediaResourceA0p);
    }

    public KOO(Object obj, Object obj2, int i) {
        this.f2461$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
