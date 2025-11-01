package com.facebook.spectrum.facebook;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.spectrum.SpectrumException;
import com.facebook.spectrum.SpectrumResult;
import com.facebook.spectrum.image.ImageSize;
import com.facebook.spectrum.image.ImageSpecification;
import com.facebook.spectrum.options.Options;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C2R7;
import p000X.C35291fi;
import p000X.C51579Ovl;
import p000X.Pe1;
import p000X.QQq;

/* loaded from: classes10.dex */
public class FacebookSpectrumLogger {
    public final C0M4 A01 = C271818c.A00(65723);
    public final C0M4 A00 = C271818c.A00(65750);

    public QQq A00(Options options, Object obj) {
        int i;
        if (!(obj instanceof CallerContext)) {
            throw AnonymousClass001.A0L(String.format(null, "unexpected caller context object %s of class %s", String.valueOf(obj), String.valueOf(obj.getClass())));
        }
        CallerContext callerContext = (CallerContext) obj;
        String strA0G = callerContext.A0G();
        String str = callerContext.A02;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        QQq qQq = new QQq((C0Js) this.A00.get(), strA0G, str);
        EncodeRequirement encodeRequirement = options.encodeRequirement;
        if (encodeRequirement == null || (i = encodeRequirement.quality) == 0) {
            qQq.A01(Pe1.A02);
        } else {
            qQq.A01(Pe1.A02);
            qQq.A01.A0C("transcoder_quality", i);
        }
        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "TranscodeOptions", (Object) String.valueOf(options));
        C24750yX.A0G(immutableMapM424of, 0);
        Map map = qQq.A03;
        map.putAll(immutableMapM424of);
        qQq.A01.A0A(map, "transcoder_extra");
        return qQq;
    }

    public void A01(SpectrumResult spectrumResult, Object obj) {
        Preconditions.checkNotNull(obj);
        QQq qQq = (QQq) obj;
        qQq.A00();
        if (spectrumResult != null) {
            boolean zA1N = AnonymousClass001.A1N(spectrumResult.isSuccessful() ? 1 : 0);
            C2R7 c2r7 = qQq.A01;
            c2r7.A0G("transcoder_success", zA1N);
            ImageSpecification imageSpecification = spectrumResult.inputImageSpecification;
            if (imageSpecification != null) {
                ImageSize imageSize = imageSpecification.size;
                int i = imageSize.width;
                int i2 = imageSize.height;
                c2r7.A0C("input_width", i);
                c2r7.A0C("input_height", i2);
                String str = imageSpecification.format.identifier;
                if (str != null) {
                    c2r7.A0E("input_type", AbstractC93754aD.A0t(str));
                }
            }
            c2r7.A0D("input_length", spectrumResult.totalBytesRead);
            ImageSpecification imageSpecification2 = spectrumResult.outputImageSpecification;
            if (imageSpecification2 != null) {
                ImageSize imageSize2 = imageSpecification2.size;
                int i3 = imageSize2.width;
                int i4 = imageSize2.height;
                c2r7.A0C("output_width", i3);
                c2r7.A0C("output_height", i4);
                String str2 = imageSpecification2.format.identifier;
                if (str2 != null) {
                    c2r7.A0E("output_type", AbstractC93754aD.A0t(str2));
                }
            }
            c2r7.A0D("output_length", spectrumResult.totalBytesWritten);
            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "TranscodeRule", (Object) String.valueOf(spectrumResult.ruleName));
            C24750yX.A0G(immutableMapM424of, 0);
            Map map = qQq.A03;
            map.putAll(immutableMapM424of);
            c2r7.A0A(map, "transcoder_extra");
        }
        C35291fi c35291fi = (C35291fi) this.A01.get();
        if (C51579Ovl.A00 == null) {
            synchronized (C51579Ovl.class) {
                if (C51579Ovl.A00 == null) {
                    C51579Ovl.A00 = new C51579Ovl(c35291fi);
                }
            }
        }
        C51579Ovl c51579Ovl = C51579Ovl.A00;
        C2R7 c2r72 = qQq.A01;
        c51579Ovl.A03(c2r72);
        if (C18960nH.A01.BYv(3)) {
            C2R7.A01(c2r72);
        }
    }

    public void A02(Exception exc, Object obj) {
        Preconditions.checkNotNull(obj);
        QQq qQq = (QQq) obj;
        if (!(exc instanceof SpectrumException)) {
            qQq.A02(exc);
            return;
        }
        SpectrumException spectrumException = (SpectrumException) exc;
        String str = spectrumException.name;
        String message = spectrumException.getMessage();
        String str2 = spectrumException.location;
        if (str != null) {
            qQq.A01.A0E("transcoder_exception", str);
        }
        if (message != null) {
            qQq.A01.A0E("transcoder_exception_message", message);
        }
        if (str2 != null) {
            qQq.A01.A0E("transcoder_exception_location", str2);
        }
    }
}
