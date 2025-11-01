package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H7L implements Function {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C5QV A03;
    public final /* synthetic */ MediaMessageFactory A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ ThreadSummary A06;
    public final /* synthetic */ ComposerAppAttribution A07;
    public final /* synthetic */ Capabilities A08;
    public final /* synthetic */ ImmutableMap A09;
    public final /* synthetic */ ImmutableMap A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;

    public H7L(Context context, FbUserSession fbUserSession, C5QV c5qv, MediaMessageFactory mediaMessageFactory, ThreadKey threadKey, ThreadSummary threadSummary, ComposerAppAttribution composerAppAttribution, Capabilities capabilities, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2, int i) {
        this.A04 = mediaMessageFactory;
        this.A05 = threadKey;
        this.A08 = capabilities;
        this.A02 = fbUserSession;
        this.A03 = c5qv;
        this.A09 = immutableMap;
        this.A0A = immutableMap2;
        this.A01 = context;
        this.A0B = str;
        this.A07 = composerAppAttribution;
        this.A00 = i;
        this.A06 = threadSummary;
        this.A0C = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.List] */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ArrayList<List> arrayListA06;
        C5VY c5vy;
        int i;
        List list = (List) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        MediaMessageFactory mediaMessageFactory = this.A04;
        if (list == null) {
            throw C18N.A0j();
        }
        ThreadKey threadKey = this.A05;
        if (this.A08.A00(40)) {
            arrayListA06 = AbstractC29301Ir.A06(AnonymousClass001.A0v(list), 1);
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                if (((MediaResource) obj2).A0R == C5VO.A0G) {
                    arrayListA0t3.add(obj2);
                }
            }
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            for (Object obj3 : list) {
                if (((MediaResource) obj3).A0R != C5VO.A0G) {
                    arrayListA0t4.add(obj3);
                }
            }
            arrayListA0t2.addAll(AbstractC29301Ir.A06(arrayListA0t4, 1));
            arrayListA06 = arrayListA0t2;
            if (!arrayListA0t3.isEmpty()) {
                int size = arrayListA0t3.size();
                RoundingMode roundingMode = RoundingMode.CEILING;
                arrayListA0t2.addAll(AbstractC29301Ir.A06(arrayListA0t3, AbstractC29171Hy.A02(roundingMode, size, AbstractC29171Hy.A02(roundingMode, size, 30))));
                arrayListA06 = arrayListA0t2;
            }
        }
        FbUserSession fbUserSession = this.A02;
        C5QV c5qv = this.A03;
        ImmutableMap immutableMap = this.A09;
        ImmutableMap immutableMap2 = this.A0A;
        Context context = this.A01;
        String str = this.A0B;
        ComposerAppAttribution composerAppAttribution = this.A07;
        int i2 = this.A00;
        ThreadSummary threadSummary = this.A06;
        String str2 = this.A0C;
        for (List<MediaResource> list2 : arrayListA06) {
            String strValueOf = str2 == null ? String.valueOf(((C51X) C273418w.A0D(mediaMessageFactory.A0E)).A02()) : str2;
            ArrayList arrayListA1E = AbstractC16250gj.A1E(C18O.A0b(C5QO.A00(threadKey)));
            if (!list2.isEmpty()) {
                switch (AbstractC93734aB.A0r(list2, 0).A0R.ordinal()) {
                    case 0:
                        i = 2;
                        break;
                    case 1:
                        i = 4;
                        break;
                    case 2:
                        i = 5;
                        break;
                    case 3:
                        i = 6;
                        break;
                    case 10:
                        i = 3;
                        break;
                    case 13:
                        i = 10;
                        break;
                    default:
                        i = 0;
                        break;
                }
                C18N.A1R(arrayListA1E, i);
                C18N.A1R(arrayListA1E, list2.size());
            }
            if (ECJ.A1P(mediaMessageFactory.A02, 98344)) {
                C18N.A1R(arrayListA1E, 151L);
            }
            C273418w.A0G(mediaMessageFactory.A03);
            C18N.A1R(arrayListA1E, 150L);
            String strA02 = ((C105094wT) C273418w.A0D(mediaMessageFactory.A0F)).A02(strValueOf, arrayListA1E, 4);
            if (strA02 == null) {
                strA02 = null;
            } else {
                ((C105094wT) C273418w.A0D(mediaMessageFactory.A0F)).A06(strA02, C5QP.A01(context, C0RG.A00), 4, 2222);
                C48c c48cA0A = C273418w.A0A(mediaMessageFactory.A05);
                c48cA0A.CkF(new C28051Cd(strValueOf), strA02);
                c48cA0A.commit();
                if (threadKey != null && (threadKey.A1L() || threadKey.A1P())) {
                    ((C105094wT) C273418w.A0D(mediaMessageFactory.A0F)).A06(strA02, null, 4, 63);
                }
                C273418w.A0G(mediaMessageFactory.A03);
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            for (MediaResource mediaResource : list2) {
                C5VS c5vsA01 = C5VS.A01(mediaResource);
                c5vsA01.A0K = threadKey;
                if (str != null && mediaResource.A0x == null) {
                    c5vsA01.A0w = str;
                }
                if (mediaResource.A0R != C5VO.A04) {
                    ExifOrientation exifOrientation = mediaResource.A0H;
                    ExifOrientation exifOrientation2 = ExifOrientation.A0A;
                    if (exifOrientation == exifOrientation2) {
                        ImmutableBiMap immutableBiMap = C0RE.A00;
                        if (i2 == 1) {
                            exifOrientation2 = ExifOrientation.A04;
                        } else if (i2 == 2) {
                            exifOrientation2 = ExifOrientation.A02;
                        }
                        c5vsA01.A04(exifOrientation2);
                    }
                }
                MediaResourceSendSource mediaResourceSendSource = mediaResource.A0Z;
                MediaResourceSendSource mediaResourceSendSource2 = MediaResourceSendSource.A03;
                if (mediaResourceSendSource == mediaResourceSendSource2) {
                    int iOrdinal = c5qv.ordinal();
                    if (iOrdinal == 13) {
                        c5vy = C5VY.A05;
                    } else if (iOrdinal != 26) {
                        if (iOrdinal == 28) {
                            c5vy = C5VY.A0L;
                        }
                        c5vsA01.A09(mediaResourceSendSource2);
                    } else {
                        c5vy = C5VY.A0B;
                    }
                    mediaResourceSendSource2 = new MediaResourceSendSource(c5vy, C5VZ.A07);
                    c5vsA01.A09(mediaResourceSendSource2);
                }
                c5vsA01.A0z = strValueOf;
                arrayListA1R.add(AbstractC93734aB.A0p(c5vsA01));
            }
            long j = threadSummary != null ? threadSummary.A06 : 0L;
            Iterator it = arrayListA1R.iterator();
            while (it.hasNext()) {
                ((C131646Hq) C273418w.A0D(mediaMessageFactory.A0B)).A00(fbUserSession, threadKey).DCs(AbstractC93734aB.A0q(it), AbstractC93754aD.A1T(arrayListA1R.size(), 1));
            }
            Message messageA0g = AbstractC93734aB.A0g(ECF.A0k(((A6P) C273418w.A0D(mediaMessageFactory.A0G)).A0F(fbUserSession, null, threadKey, composerAppAttribution, ImmutableList.m410of(), strValueOf, "", ImmutableList.m410of(), arrayListA1R, RegularImmutableMap.A03, j)));
            C5QF c5qfA0k = ECF.A0k(messageA0g);
            ImmutableMap.Builder builderA15 = ECF.A15();
            builderA15.putAll(messageA0g.A1B);
            builderA15.putAll(immutableMap);
            c5qfA0k.A0J(builderA15.build());
            ImmutableMap.Builder builderA152 = ECF.A15();
            builderA152.putAll(messageA0g.A1C);
            builderA152.putAll(immutableMap2);
            c5qfA0k.A0K(builderA152.build());
            c5qfA0k.A1r = strA02;
            arrayListA0t.add(AbstractC93734aB.A0g(c5qfA0k));
        }
        return AbstractC07670Bu.A00(arrayListA0t);
    }
}
