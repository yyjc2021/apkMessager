package com.meta.metaai.imagine.video.trimmer;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC066207a;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41141Jcq;
import p000X.AbstractC54083QoE;
import p000X.AbstractC85313yE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C03G;
import p000X.C03R;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C43760Kki;
import p000X.C4KY;
import p000X.C53692QXa;
import p000X.C53733QZw;
import p000X.C53734QZx;
import p000X.C53763Qaa;
import p000X.C53897QiD;
import p000X.C53903QiJ;
import p000X.C53936QjG;
import p000X.C54044Qmv;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55726RnR;
import p000X.InterfaceC55825RqL;
import p000X.InterfaceC55918RsM;
import p000X.InterfaceC56077RvR;
import p000X.PfR;
import p000X.QJA;
import p000X.QZ6;
import p000X.TSj;

@DebugMetadata(m488c = "com.meta.metaai.imagine.video.trimmer.VideoTrimmerUtil$extractFrames$2", m489f = "VideoTrimmerUtil.kt", i = {}, m490l = {242}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class VideoTrimmerUtil$extractFrames$2 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC55918RsM $codecMuxerFactory;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $fps;
    public final /* synthetic */ InterfaceC55825RqL $frameRendererFactory;
    public final /* synthetic */ int $frameWidth;
    public final /* synthetic */ InterfaceC55726RnR $mediaDemuxerFactory;
    public final /* synthetic */ InterfaceC56077RvR $mediaMetadataExtractor;
    public final /* synthetic */ Function1 $onError;
    public final /* synthetic */ File $untrimmedVideo;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTrimmerUtil$extractFrames$2(Context context, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55918RsM interfaceC55918RsM, InterfaceC55825RqL interfaceC55825RqL, File file, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.$untrimmedVideo = file;
        this.$fps = i;
        this.$mediaDemuxerFactory = interfaceC55726RnR;
        this.$frameRendererFactory = interfaceC55825RqL;
        this.$context = context;
        this.$codecMuxerFactory = interfaceC55918RsM;
        this.$mediaMetadataExtractor = interfaceC56077RvR;
        this.$frameWidth = i2;
        this.$onError = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        File file = this.$untrimmedVideo;
        int i = this.$fps;
        InterfaceC55726RnR interfaceC55726RnR = this.$mediaDemuxerFactory;
        InterfaceC55825RqL interfaceC55825RqL = this.$frameRendererFactory;
        Context context = this.$context;
        InterfaceC55918RsM interfaceC55918RsM = this.$codecMuxerFactory;
        VideoTrimmerUtil$extractFrames$2 videoTrimmerUtil$extractFrames$2 = new VideoTrimmerUtil$extractFrames$2(context, this.$mediaMetadataExtractor, interfaceC55726RnR, interfaceC55918RsM, interfaceC55825RqL, file, interfaceC09350Kg, this.$onError, i, this.$frameWidth);
        videoTrimmerUtil$extractFrames$2.L$0 = obj;
        return videoTrimmerUtil$extractFrames$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((VideoTrimmerUtil$extractFrames$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) this.L$0;
            C53733QZw c53733QZwA00 = AbstractC41141Jcq.A00(this.$untrimmedVideo);
            if (c53733QZwA00 == null) {
                throw AnonymousClass001.A0P("Failed to extract video metadata");
            }
            C53734QZx c53734QZx = new C53734QZx();
            int i2 = this.$frameWidth;
            C03R c03rA01 = AbstractC41141Jcq.A01(c53733QZwA00);
            c53734QZx.A0C = i2;
            c53734QZx.A0A = (int) (i2 * (AbstractC22356AkH.A04(c03rA01) / AbstractC22357AkI.A04(c03rA01)));
            C53763Qaa c53763Qaa = new C53763Qaa();
            AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A05, 0L), new C53897QiD(this.$untrimmedVideo).A00());
            C54044Qmv c54044Qmv = new C54044Qmv(c53763Qaa);
            C53692QXa c53692QXa = new C53692QXa();
            c53692QXa.A0A = c54044Qmv;
            c53692QXa.A08 = c53734QZx;
            c53692QXa.A0K = true;
            QZ6 qz6 = new QZ6(c53692QXa);
            int i3 = this.$fps;
            long j = c53733QZwA00.A07;
            int iCeil = (int) Math.ceil((j / 1000.0f) * i3);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            ArrayList arrayListA0u = AnonymousClass001.A0u(iCeil);
            for (int i4 = 0; i4 < iCeil; i4++) {
                arrayListA0u.add(null);
            }
            c03gA0x.element = TSj.A01(arrayListA0u);
            QJA qja = new QJA(this.$onError, c03gA0x, c4ky);
            C53903QiJ c53903QiJA0A = AbstractC54083QoE.A0A(this.$context, null, null, this.$mediaMetadataExtractor, null, this.$mediaDemuxerFactory, null, this.$codecMuxerFactory, this.$frameRendererFactory, qz6, qja, null, 0, 65248);
            C066307b c066307bA09 = AbstractC066207a.A09(0, iCeil);
            ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(new Long((j / iCeil) * AbstractC22352AkD.A03(it) * 1000));
            }
            C53903QiJ.A02(c53903QiJA0A, AbstractC12100Xa.A0g(arrayListA1R));
            c53903QiJA0A.A03();
            C43760Kki c43760KkiA01 = C43760Kki.A01(c53903QiJA0A, 15);
            this.label = 1;
            if (AbstractC85313yE.A00(this, c43760KkiA01, c4ky) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
