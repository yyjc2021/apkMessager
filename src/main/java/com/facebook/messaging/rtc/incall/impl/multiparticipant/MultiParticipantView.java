package com.facebook.messaging.rtc.incall.impl.multiparticipant;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import com.facebook.messaging.rtc.incall.impl.widgets.CallBackgroundView;
import com.facebook.messaging.rtc.incall.impl.widgets.gradientbackground.GradientCallBackgroundView;
import com.facebook.messaging.rtc.views.rtcomnigridview.RtcOmniGridView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import java.util.HashMap;
import java.util.Iterator;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165637oT;
import p000X.AbstractC49542Gf;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C02M;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C186348pq;
import p000X.C186548qD;
import p000X.C189628wW;
import p000X.C189748wi;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C40561pr;
import p000X.C43961wV;
import p000X.C8HG;
import p000X.C8HH;
import p000X.C8HI;
import p000X.C8HL;
import p000X.C8HM;
import p000X.C8Ki;
import p000X.C8r3;
import p000X.C91P;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22196AhU;
import p000X.InterfaceC22320Ajh;
import p000X.ViewOnTouchListenerC190798ya;

/* loaded from: classes5.dex */
public final class MultiParticipantView extends CustomFrameLayout implements InterfaceC22320Ajh {
    public View A00;
    public C8HG A01;
    public CallBackgroundView A02;
    public GradientCallBackgroundView A03;
    public C43961wV A04;
    public C43961wV A05;
    public C43961wV A06;
    public C43961wV A07;
    public C43961wV A08;
    public RtcOmniGridView A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final InterfaceC22196AhU A0G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiParticipantView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0F = AnonymousClass016.A01(new C186548qD(this, 24));
        Integer num = C0RG.A0C;
        this.A0D = C186548qD.A00(num, this, 22);
        this.A0E = C186548qD.A00(num, this, 23);
        this.A0A = C27791Ba.A00(AbstractC93734aB.A0B(this), 67472);
        this.A0B = C273318u.A00(66848);
        this.A0C = AnonymousClass016.A01(new C186548qD(this, 21));
        this.A0G = new InterfaceC22196AhU() { // from class: X.8Gr
            @Override // p000X.InterfaceC22196AhU
            public void AOD(float f, float f2) {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOE(float f, float f2) {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOF() {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOH() {
                C8Ki c8Ki = (C8Ki) this.A00.A0E.getValue();
                if (((C8GT) C273418w.A0D(c8Ki.A0G)).A05(((AbstractC191338zW) c8Ki).A01)) {
                    return;
                }
                C8HQ c8hqA01 = C8Ki.A01(c8Ki);
                c8hqA01.A0I = !c8hqA01.A0I;
                Iterator it = c8hqA01.A0Z.iterator();
                while (it.hasNext()) {
                    ((AbstractC190198xY) it.next()).A04();
                }
            }
        };
        A00();
    }

    private final void A00() {
        C02M.A05("MultiParticipantView.init", -962785886);
        try {
            Context context = getContext();
            View.inflate(context, C01932._name_removed__res_0x7f1e0515, this);
            C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b136a)).A04();
            RtcOmniGridView rtcOmniGridView = (RtcOmniGridView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1369);
            this.A01 = new C8HG(rtcOmniGridView);
            this.A09 = rtcOmniGridView;
            HashMap map = new HashMap();
            map.put(0, new C8HH());
            map.put(1, new C8HI());
            rtcOmniGridView.A0A(map);
            ((C189628wW) rtcOmniGridView).A03 = new C8HL(this);
            ((C189628wW) rtcOmniGridView).A00 = new ViewOnTouchListenerC190798ya(this, rtcOmniGridView, 2);
            rtcOmniGridView.A00 = new C8HM(this, rtcOmniGridView);
            this.A07 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ce2));
            View view = new View(context);
            this.A00 = view;
            addView(view);
            this.A05 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06ec));
            this.A04 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0455));
            this.A08 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d75));
            this.A06 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0769));
            C02M.A00(-579958772);
        } catch (Throwable th) {
            C02M.A00(482062482);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x017a A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b A[Catch: all -> 0x0194, TRY_LEAVE, TryCatch #1 {all -> 0x0194, blocks: (B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:114:0x0084, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4 A[Catch: all -> 0x01a1, TRY_ENTER, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b A[Catch: all -> 0x01a1, TRY_ENTER, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0133 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016a A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000e, B:5:0x0018, B:8:0x001e, B:108:0x019c, B:109:0x01a0, B:19:0x006b, B:20:0x006e, B:23:0x0075, B:24:0x007a, B:34:0x00a0, B:37:0x00ad, B:39:0x00b1, B:41:0x00b7, B:43:0x00bb, B:44:0x00be, B:47:0x00c4, B:49:0x00c8, B:51:0x00ce, B:53:0x00d2, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:63:0x00eb, B:66:0x0106, B:69:0x010c, B:79:0x0122, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:89:0x013a, B:91:0x013f, B:93:0x0143, B:95:0x014c, B:96:0x0158, B:97:0x0162, B:99:0x016a, B:100:0x0176, B:101:0x017a, B:86:0x0133, B:88:0x0137, B:74:0x0116, B:77:0x011c, B:104:0x018c, B:54:0x00d6, B:56:0x00da, B:107:0x0195, B:18:0x0067, B:11:0x003a, B:14:0x0040, B:16:0x005f, B:26:0x0084, B:30:0x008c, B:32:0x0090, B:33:0x009b), top: B:113:0x000e, inners: #1 }] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        View view;
        String str;
        C43961wV c43961wV;
        C43961wV c43961wV2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        long j;
        View view2;
        View view3;
        C189748wi c189748wi = (C189748wi) interfaceC21880Abz;
        C24750yX.A0G(c189748wi, 0);
        C02M.A05("MultiParticipantView.render", -587378378);
        try {
            boolean z = c189748wi.A0A;
            boolean z2 = c189748wi.A04;
            if (z) {
                View view4 = this.A03;
                view3 = view4;
                view = view4;
                if (z2) {
                    if (view4 == null) {
                        GradientCallBackgroundView gradientCallBackgroundView = (GradientCallBackgroundView) AbstractC07540Bh.A02(((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0972)).inflate(), R.id._name_removed__res_0x7f0b0971);
                        this.A03 = gradientCallBackgroundView;
                        view3 = gradientCallBackgroundView;
                        if (gradientCallBackgroundView == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                    view3.setVisibility(0);
                }
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                View view5 = this.A02;
                view3 = view5;
                view = view5;
                if (z2) {
                    if (view5 == null) {
                        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0376);
                        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
                        CallBackgroundView callBackgroundView = (CallBackgroundView) AbstractC07540Bh.A02(((ViewStub) viewA02).inflate(), R.id._name_removed__res_0x7f0b0375);
                        this.A02 = callBackgroundView;
                        view3 = callBackgroundView;
                        if (callBackgroundView == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                    view3.setVisibility(0);
                }
                if (view != null) {
                }
            }
            C8HG c8hg = this.A01;
            if (c8hg != null) {
                C02M.A05("ScrollableGridRecyclerViewBinder.bind", 533078146);
                if (!z2) {
                    try {
                        int i = c189748wi.A01;
                        if (i == 3 || i == 4) {
                            c8hg.A00.setVisibility(8);
                        } else {
                            C186348pq c186348pq = c189748wi.A02;
                            if (c186348pq != null) {
                                RtcOmniGridView rtcOmniGridView = c8hg.A00;
                                rtcOmniGridView.setVisibility(0);
                                rtcOmniGridView.A0B(c186348pq, c189748wi.A03);
                            }
                        }
                        C02M.A00(-613525469);
                        int i2 = c189748wi.A01;
                        str = "dominantSpeakerViewStubHolder";
                        if (i2 == 2) {
                            C43961wV c43961wV3 = this.A05;
                            if (c43961wV3 != null) {
                                if (!c43961wV3.A06()) {
                                    C43961wV c43961wV4 = this.A05;
                                    if (c43961wV4 != null) {
                                        c43961wV4.A04();
                                        if (c189748wi.A09) {
                                        }
                                    }
                                }
                            }
                        } else if (c189748wi.A09) {
                            C43961wV c43961wV5 = this.A07;
                            if (c43961wV5 != null) {
                                c43961wV5.A03();
                                c43961wV = this.A05;
                                if (c43961wV != null) {
                                }
                            }
                            C24750yX.A0O("localMediaShareMirrorContainerStub");
                        } else {
                            C43961wV c43961wV6 = this.A07;
                            if (c43961wV6 != null) {
                                if (!c43961wV6.A06()) {
                                    C43961wV c43961wV7 = this.A07;
                                    if (c43961wV7 != null) {
                                        c43961wV7.A04();
                                    }
                                }
                                c43961wV = this.A05;
                                if (c43961wV != null) {
                                    if (c43961wV.A06()) {
                                        C43961wV c43961wV8 = this.A05;
                                        if (c43961wV8 != null) {
                                            View viewA09 = AbstractC93744aC.A09(c43961wV8);
                                            int i3 = c189748wi.A00;
                                            C273418w.A0G(this.A0B);
                                            C24750yX.A0F(viewA09.animate().translationY(-i3));
                                            if (i2 != 4) {
                                            }
                                        }
                                    } else if (i2 != 4) {
                                        c43961wV2 = this.A08;
                                        str = "mediaGridParticipantsViewStubHolder";
                                        if (c43961wV2 != null) {
                                            if (!c43961wV2.A05()) {
                                                c43961wV2.A01();
                                            }
                                            str = "effectOverlayViewStubHolder";
                                            if (c189748wi.A08) {
                                                C43961wV c43961wV9 = this.A06;
                                                if (c43961wV9 != null) {
                                                    c43961wV9.A04();
                                                    if (c189748wi.A06 || c189748wi.A07) {
                                                        viewPropertyAnimatorTranslationY = animate().translationY(0.0f);
                                                        j = 0;
                                                    } else {
                                                        this.A0C.getValue();
                                                        viewPropertyAnimatorTranslationY = animate().translationY(c189748wi.A05 ? C0DE.A02(AbstractC93734aB.A0B(this), R.attr._name_removed__res_0x7f0407ed, 0) : 0.0f);
                                                        j = 300;
                                                    }
                                                    viewPropertyAnimatorTranslationY.setDuration(j);
                                                    view2 = this.A00;
                                                    if (view2 != null) {
                                                        view2.setFocusable(false);
                                                        view2.setContentDescription(null);
                                                        view2.setImportantForAccessibility(2);
                                                        view2.setAccessibilityDelegate(null);
                                                    }
                                                    AbstractC49542Gf.A04(this, 1);
                                                    C02M.A00(72331842);
                                                    return;
                                                }
                                            } else {
                                                C43961wV c43961wV10 = this.A06;
                                                if (c43961wV10 != null) {
                                                    c43961wV10.A03();
                                                    if (c189748wi.A06) {
                                                        viewPropertyAnimatorTranslationY = animate().translationY(0.0f);
                                                        j = 0;
                                                    }
                                                    viewPropertyAnimatorTranslationY.setDuration(j);
                                                    view2 = this.A00;
                                                    if (view2 != null) {
                                                    }
                                                    AbstractC49542Gf.A04(this, 1);
                                                    C02M.A00(72331842);
                                                    return;
                                                }
                                            }
                                        }
                                    } else if (i2 == 3) {
                                        c43961wV2 = this.A04;
                                        str = "chicletParticipantsViewStubHolder";
                                        if (c43961wV2 != null) {
                                            if (!c43961wV2.A05()) {
                                                c43961wV2.A01();
                                            }
                                            str = "effectOverlayViewStubHolder";
                                            if (c189748wi.A08) {
                                            }
                                        }
                                    } else {
                                        str = "effectOverlayViewStubHolder";
                                        if (c189748wi.A08) {
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O("localMediaShareMirrorContainerStub");
                        }
                    } catch (Throwable th) {
                        C02M.A00(-2034714884);
                        throw th;
                    }
                }
            }
            str = "gridViewStateBinder";
            C24750yX.A0O(str);
        } catch (Throwable th2) {
            C02M.A00(581193173);
            throw th2;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(565108081);
        super.onAttachedToWindow();
        RtcOmniGridView rtcOmniGridView = this.A09;
        if (rtcOmniGridView != null) {
            InterfaceC22196AhU interfaceC22196AhU = this.A0G;
            C24750yX.A0G(interfaceC22196AhU, 0);
            rtcOmniGridView.A0G.A0L.add(interfaceC22196AhU);
        }
        ((C8r3) this.A0E.getValue()).A0Z(this);
        C0DX.A0C(-1108199423, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C8Ki c8Ki = (C8Ki) this.A0E.getValue();
        C24750yX.A0C(getContext());
        C8Ki.A04(c8Ki, AbstractC165637oT.A0k(c8Ki.A0E));
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws Throwable {
        int iA06 = C0DX.A06(1471041706);
        ((C8r3) this.A0E.getValue()).A0X();
        C8HG c8hg = this.A01;
        if (c8hg == null) {
            C24750yX.A0O("gridViewStateBinder");
            throw C0RU.createAndThrow();
        }
        c8hg.A00.A0B(C91P.A00(), false);
        RtcOmniGridView rtcOmniGridView = this.A09;
        if (rtcOmniGridView != null) {
            InterfaceC22196AhU interfaceC22196AhU = this.A0G;
            C24750yX.A0G(interfaceC22196AhU, 0);
            rtcOmniGridView.A0G.A0L.remove(interfaceC22196AhU);
        }
        super.onDetachedFromWindow();
        C0DX.A0C(1244178231, iA06);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-363507188);
        super.onSizeChanged(i, i2, i3, i4);
        C8Ki c8Ki = (C8Ki) this.A0E.getValue();
        C8Ki.A04(c8Ki, ((C40561pr) c8Ki.A0E.A00.get()).A01());
        C0DX.A0C(849619428, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiParticipantView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0F = AnonymousClass016.A01(new C186548qD(this, 24));
        Integer num = C0RG.A0C;
        this.A0D = C186548qD.A00(num, this, 22);
        this.A0E = C186548qD.A00(num, this, 23);
        this.A0A = C27791Ba.A00(AbstractC93734aB.A0B(this), 67472);
        this.A0B = C273318u.A00(66848);
        this.A0C = AnonymousClass016.A01(new C186548qD(this, 21));
        this.A0G = new InterfaceC22196AhU() { // from class: X.8Gr
            @Override // p000X.InterfaceC22196AhU
            public void AOD(float f, float f2) {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOE(float f, float f2) {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOF() {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOH() {
                C8Ki c8Ki = (C8Ki) this.A00.A0E.getValue();
                if (((C8GT) C273418w.A0D(c8Ki.A0G)).A05(((AbstractC191338zW) c8Ki).A01)) {
                    return;
                }
                C8HQ c8hqA01 = C8Ki.A01(c8Ki);
                c8hqA01.A0I = !c8hqA01.A0I;
                Iterator it = c8hqA01.A0Z.iterator();
                while (it.hasNext()) {
                    ((AbstractC190198xY) it.next()).A04();
                }
            }
        };
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiParticipantView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0F = AnonymousClass016.A01(new C186548qD(this, 24));
        Integer num = C0RG.A0C;
        this.A0D = AnonymousClass016.A00(num, new C186548qD(this, 22));
        this.A0E = AnonymousClass016.A00(num, new C186548qD(this, 23));
        Context context2 = getContext();
        C24750yX.A0C(context2);
        this.A0A = C27791Ba.A00(context2, 67472);
        this.A0B = C273318u.A00(66848);
        this.A0C = AnonymousClass016.A01(new C186548qD(this, 21));
        this.A0G = new InterfaceC22196AhU() { // from class: X.8Gr
            @Override // p000X.InterfaceC22196AhU
            public void AOD(float f, float f2) {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOE(float f, float f2) {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOF() {
            }

            @Override // p000X.InterfaceC22196AhU
            public void AOH() {
                C8Ki c8Ki = (C8Ki) this.A00.A0E.getValue();
                if (((C8GT) C273418w.A0D(c8Ki.A0G)).A05(((AbstractC191338zW) c8Ki).A01)) {
                    return;
                }
                C8HQ c8hqA01 = C8Ki.A01(c8Ki);
                c8hqA01.A0I = !c8hqA01.A0I;
                Iterator it = c8hqA01.A0Z.iterator();
                while (it.hasNext()) {
                    ((AbstractC190198xY) it.next()).A04();
                }
            }
        };
        A00();
    }
}
