package com.facebook.messaging.media.editing.virtualvideoplayer.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.TextureView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.resources.p103ui.FbTextureView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.CustomFrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40373JBq;
import p000X.AbstractC41810Jo3;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C03b;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C21742AZd;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C3Q3;
import p000X.C40624JLs;
import p000X.C51680OxZ;
import p000X.C51849P6g;
import p000X.C53446QHs;
import p000X.C53917Qif;
import p000X.C54044Qmv;
import p000X.ECK;
import p000X.GDL;
import p000X.InterfaceC44622Kzg;
import p000X.InterfaceC55734RnZ;
import p000X.InterfaceC55825RqL;
import p000X.JVN;
import p000X.JVO;
import p000X.JXQ;
import p000X.KHQ;
import p000X.KHT;
import p000X.KHU;
import p000X.P6X;
import p000X.PfR;
import p000X.QL7;
import p000X.QSS;
import p000X.QSX;
import p000X.QSi;
import p000X.QXN;
import p000X.TextureViewSurfaceTextureListenerC54161QxQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MultimediaEditorVirtualVideoPlayerView extends CustomFrameLayout {
    public JVN A00;
    public C40624JLs A01;
    public JXQ A02;
    public InterfaceC55825RqL A03;
    public InterfaceC55734RnZ A04;
    public TextureView A05;
    public ValueMapFilterModel A06;
    public ValueMapFilterModel A07;
    public MessengerIgluFilter A08;
    public MessengerIgluFilter A09;
    public final C273418w A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultimediaEditorVirtualVideoPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        MessengerIgluFilter messengerIgluFilter = MessengerIgluFilter.A0A;
        this.A08 = messengerIgluFilter;
        this.A06 = AbstractC41810Jo3.A01("normal");
        this.A09 = messengerIgluFilter;
        this.A07 = AbstractC41810Jo3.A01("normal");
        this.A0A = C273518x.A00(100976);
    }

    public final Bitmap A0U() {
        TextureView textureView = this.A05;
        if (textureView == null) {
            throw AnonymousClass001.A0P("TextureView is null!");
        }
        if (!textureView.isAvailable()) {
            throw AnonymousClass001.A0P("TextureView is not available!");
        }
        if (textureView.getWidth() == 0 || textureView.getHeight() == 0) {
            throw AnonymousClass001.A0P("TextureView width or height is 0!");
        }
        return textureView.getBitmap();
    }

    public final void A0V() {
        JXQ jxq;
        InterfaceC55734RnZ interfaceC55734RnZ = this.A04;
        if (interfaceC55734RnZ != null && (jxq = this.A02) != null) {
            jxq.A0D.remove(interfaceC55734RnZ);
        }
        JXQ jxq2 = this.A02;
        if (jxq2 != null) {
            jxq2.A0D.clear();
            InterfaceC44622Kzg interfaceC44622Kzg = jxq2.A09;
            if (interfaceC44622Kzg != null) {
                interfaceC44622Kzg.release();
            }
            jxq2.A09 = null;
        }
        this.A02 = null;
        removeView(this.A05);
    }

    public final void A0W(float f, float f2, float f3, float f4) {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f5 = width;
        float f6 = (f / f5) * 2.0f;
        float f7 = height;
        float f8 = (f2 / f7) * (f7 / f5) * 2.0f;
        JXQ jxq = this.A02;
        if (jxq != null) {
            P6X p6x = new P6X(f6, -f8, f3, -f4, 1.0f, false, true);
            InterfaceC44622Kzg interfaceC44622Kzg = jxq.A09;
            if (interfaceC44622Kzg != null) {
                interfaceC44622Kzg.DHy(PfR.A05, p6x, "layout_media_effect");
            }
        }
    }

    public final void A0X(long j) {
        InterfaceC44622Kzg interfaceC44622Kzg;
        JXQ jxq = this.A02;
        if (jxq != null && (interfaceC44622Kzg = jxq.A09) != null) {
            interfaceC44622Kzg.CuY(j);
        }
        JXQ jxq2 = this.A02;
        if (jxq2 != null) {
            jxq2.A01();
        }
    }

    public final void A0Y(FbUserSession fbUserSession, QSS qss, C54044Qmv c54044Qmv, QSX qsx, String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        if (this.A02 == null) {
            TextureView fbTextureView = this.A05;
            if (fbTextureView == null) {
                fbTextureView = new FbTextureView(getContext());
            }
            AbstractC22355AkG.A15(fbTextureView, -1);
            addView(fbTextureView, 0);
            this.A05 = fbTextureView;
            Context contextA0B = AbstractC93734aB.A0B(this);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C3Q3 c3q3 = C18N.A1X(C1CO.A03(), 72341671765220830L) ? new C3Q3() : null;
            InterfaceC55825RqL interfaceC55825RqLA01 = this.A03;
            if (interfaceC55825RqLA01 == null) {
                boolean z = !C18N.A1X(C1CO.A03(), 72341671765810660L);
                Boolean boolValueOf = Boolean.valueOf(zA0Q);
                QXN qxn = new QXN(null, null, boolValueOf, boolValueOf, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), 100, 1.0f, z, zA0Q, false, zA0Q);
                interfaceC55825RqLA01 = QSi.A01(contextA0B, qxn, new C51680OxZ(contextA0B, fbUserSession, qxn));
                this.A03 = interfaceC55825RqLA01;
            }
            Map mapA0x = C18O.A0x(AbstractC76793hO.A00(1), str2);
            KHQ khq = new KHQ(C0RG.A01, -1, false);
            C03b c03bA01 = AnonymousClass016.A01(new C21742AZd(contextA0B, 39));
            C53917Qif c53917Qif = new C53917Qif();
            C24750yX.A0G(c03bA01, 7);
            JXQ jxq = new JXQ();
            jxq.A00 = contextA0B;
            jxq.A07 = interfaceC55825RqLA01;
            jxq.A01 = c3q3;
            jxq.A0B = str;
            jxq.A04 = khq;
            jxq.A0E = c03bA01;
            jxq.A0C = mapA0x;
            jxq.A05 = c53917Qif;
            jxq.A02 = AbstractC165607oQ.A0L();
            jxq.A0D = AbstractC165607oQ.A1B();
            jxq.A08 = new C51849P6g(new TextureViewSurfaceTextureListenerC54161QxQ(jxq, 4), fbTextureView, zA0Q, zA0Q);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jxq.A03 = new JVO(this);
            this.A02 = jxq;
            KHU khu = new KHU(this, 3);
            jxq.A0D.add(khu);
            this.A04 = khu;
            JXQ jxq2 = this.A02;
            if (jxq2 != null) {
                KHT kht = new KHT(this);
                InterfaceC44622Kzg interfaceC44622Kzg = jxq2.A09;
                if (interfaceC44622Kzg != null) {
                    interfaceC44622Kzg.D2t(kht);
                }
            }
        }
        JXQ jxq3 = this.A02;
        if (jxq3 != null) {
            QL7 ql7 = new QL7(C18N.A1X(C1CO.A03(), 72340593728493137L) ? new C53446QHs(new UserFlowLoggerImpl(C273418w.A0C(jxq3.A02)), 791877554) : null, qss, null, null, null, c54044Qmv, null, qsx, AnonymousClass001.A0x(), 3000000, 5, 0, 1280, 720, false, zA0Q);
            jxq3.A0A = ql7;
            jxq3.A06 = ql7.A0B;
            JXQ.A00(jxq3);
        }
        JXQ jxq4 = this.A02;
        if (jxq4 != null) {
            jxq4.A01();
        }
        C273418w.A0C(((GDL) C273418w.A0D(this.A0A)).A01).markerAnnotate(481241022, 0, "is_vvp", zA0Q);
    }

    public final void A0Z(MessengerIgluFilter messengerIgluFilter, MessengerIgluFilter messengerIgluFilter2, float f) {
        InterfaceC44622Kzg interfaceC44622Kzg;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (messengerIgluFilter != this.A08) {
            this.A08 = messengerIgluFilter;
            ValueMapFilterModel valueMapFilterModelA01 = AbstractC41810Jo3.A01(messengerIgluFilter.filterId);
            this.A06 = valueMapFilterModelA01;
            valueMapFilterModelA01.A04("strength", Float.valueOf(0.5f));
        }
        if (messengerIgluFilter2 != this.A09) {
            this.A09 = messengerIgluFilter2;
            ValueMapFilterModel valueMapFilterModelA012 = AbstractC41810Jo3.A01(messengerIgluFilter2.filterId);
            this.A07 = valueMapFilterModelA012;
            valueMapFilterModelA012.A04("strength", Float.valueOf(0.5f));
        }
        linkedHashMapA10.put("left_filter", this.A06);
        linkedHashMapA10.put("right_filter", this.A07);
        linkedHashMapA10.put("split", Float.valueOf(f));
        AbstractC36439HSu.A19(this);
        JXQ jxq = this.A02;
        if (jxq == null || (interfaceC44622Kzg = jxq.A09) == null) {
            return;
        }
        interfaceC44622Kzg.DIE("swipe_filter_id", linkedHashMapA10);
    }

    public final void A0a(int[] iArr) {
        InterfaceC44622Kzg interfaceC44622Kzg;
        Map mapA0y = AbstractC93754aD.A0y("u_bottomColor", AbstractC40373JBq.A00(iArr[1]), C18N.A17("u_topColor", AbstractC40373JBq.A00(iArr[0])));
        AbstractC36439HSu.A19(this);
        JXQ jxq = this.A02;
        if (jxq == null || (interfaceC44622Kzg = jxq.A09) == null) {
            return;
        }
        interfaceC44622Kzg.DIE("gradient_filter_id", mapA0y);
    }

    @Override // android.view.View
    public void setRotation(float f) {
    }

    @Override // android.view.View
    public void setScaleX(float f) {
    }

    @Override // android.view.View
    public void setScaleY(float f) {
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultimediaEditorVirtualVideoPlayerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MultimediaEditorVirtualVideoPlayerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultimediaEditorVirtualVideoPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
