package com.facebook.fbavatar.cdsavatareditor.richavatarretextureview.impl;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C118825ig;
import p000X.C174978Eu;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C29003Dkt;
import p000X.C38286IEv;
import p000X.C48M;
import p000X.C4D0;
import p000X.C51661OxE;
import p000X.C51664OxH;
import p000X.C51665OxI;
import p000X.C51667OxK;
import p000X.C51668OxL;
import p000X.C51671OxO;
import p000X.C51672OxP;
import p000X.C51678OxX;
import p000X.C51698OyQ;
import p000X.C51707Oya;
import p000X.C51769P2a;
import p000X.C51773P2e;
import p000X.C51775P2g;
import p000X.C52730PsO;
import p000X.C52944Pw6;
import p000X.C52945Pw7;
import p000X.C53460QIj;
import p000X.C53874Qhl;
import p000X.C54189Qxv;
import p000X.C54453R6m;
import p000X.C54457R6q;
import p000X.C90R;
import p000X.D51;
import p000X.HTZ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC22245AiP;
import p000X.InterfaceC44543KyP;
import p000X.InterfaceC55625Rln;
import p000X.InterfaceC55689Rmq;
import p000X.InterfaceC55856Rr9;
import p000X.InterfaceC56051Ruz;
import p000X.InterfaceC56057Rv5;
import p000X.InterfaceC56062RvB;
import p000X.InterfaceC56129RwU;
import p000X.InterfaceC56130RwV;
import p000X.InterfaceC56139Rwe;
import p000X.InterfaceC56140Rwf;
import p000X.InterfaceC56142Rwh;
import p000X.InterfaceC56144Rwj;
import p000X.InterfaceC56145Rwk;
import p000X.InterfaceC56147Rwm;
import p000X.InterfaceC56148Rwn;
import p000X.InterfaceC56149Rwo;
import p000X.InterfaceC56150Rwp;
import p000X.InterfaceC56151Rwq;
import p000X.InterfaceC56152Rwr;
import p000X.InterfaceC56157Rww;
import p000X.L6I;
import p000X.L6J;
import p000X.L6K;
import p000X.NiS;
import p000X.OxR;
import p000X.P1t;
import p000X.P2P;
import p000X.P2T;
import p000X.P2V;
import p000X.P2W;
import p000X.P35;
import p000X.P3F;
import p000X.QED;
import p000X.QEK;
import p000X.QH1;
import p000X.QJU;
import p000X.QMV;
import p000X.QN8;
import p000X.QOQ;
import p000X.QWL;
import p000X.QYK;
import p000X.R2H;
import p000X.R2M;
import p000X.R2N;
import p000X.R2Y;
import p000X.R31;
import p000X.R34;
import p000X.R5S;
import p000X.R5U;
import p000X.R7L;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class AvatarRetextureSparkPreviewController {
    public R34 A00;
    public C38286IEv A01;
    public C54189Qxv A02;
    public InterfaceC44543KyP A03;
    public C48M A04;
    public boolean A05;

    public static final void A00(InterfaceC55856Rr9 interfaceC55856Rr9, R5U r5u, QOQ qoq, QN8 qn8, InterfaceC22245AiP interfaceC22245AiP) {
        C18Q.A0W(interfaceC22245AiP, interfaceC55856Rr9, qoq);
        P2T p2t = new P2T(r5u);
        p2t.A00 = interfaceC55856Rr9;
        p2t.A02 = qoq;
        p2t.A03 = qn8;
        p2t.A01 = new QED(p2t);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        P2P p2p = new P2P(r5u);
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        p2p.A00 = arrayListA0u;
        arrayListA0u.add(interfaceC22245AiP);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5u.A01(p2p, InterfaceC56139Rwe.A00);
        r5u.A01(p2t, InterfaceC56144Rwj.A00);
    }

    public static void A01(R34 r34, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", obj);
        jSONObject.put("data", obj2);
        r34.A01.A00(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x05ec A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x061c A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0624 A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0631 A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x066f A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0677 A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0684 A[Catch: all -> 0x06a5, TryCatch #0 {all -> 0x06a5, blocks: (B:19:0x008f, B:21:0x00af, B:24:0x00c5, B:25:0x00cc, B:26:0x00cd, B:28:0x01bd, B:29:0x01c7, B:31:0x01d4, B:32:0x01e0, B:34:0x01e8, B:35:0x01f4, B:37:0x01ff, B:38:0x0220, B:40:0x0226, B:42:0x022f, B:43:0x023d, B:45:0x0243, B:55:0x0337, B:57:0x03d3, B:58:0x03e6, B:60:0x042f, B:61:0x043d, B:62:0x0470, B:64:0x04db, B:65:0x04e7, B:67:0x04f4, B:68:0x0500, B:70:0x050d, B:71:0x0519, B:73:0x051d, B:74:0x0529, B:76:0x0532, B:77:0x0539, B:85:0x057c, B:87:0x0589, B:89:0x059c, B:91:0x05a0, B:92:0x05b1, B:94:0x05b7, B:95:0x05b9, B:97:0x05bf, B:114:0x05ec, B:116:0x05f0, B:117:0x05f7, B:118:0x05f8, B:119:0x0616, B:121:0x061c, B:122:0x061e, B:124:0x0624, B:130:0x0631, B:132:0x0635, B:133:0x063c, B:134:0x063d, B:135:0x064c, B:137:0x0652, B:138:0x0666, B:139:0x0669, B:141:0x066f, B:142:0x0671, B:144:0x0677, B:150:0x0684, B:152:0x0688, B:153:0x068f, B:154:0x0690, B:102:0x05d0, B:104:0x05d4, B:105:0x05d6, B:107:0x05dc, B:101:0x05c8, B:86:0x0582, B:80:0x055d, B:82:0x056c, B:83:0x0579, B:46:0x0253, B:47:0x0282, B:49:0x0288, B:50:0x028c, B:51:0x0294, B:53:0x029a, B:54:0x02aa, B:41:0x022a), top: B:161:0x008f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(FrameLayout frameLayout, LifecycleOwner lifecycleOwner, C38286IEv c38286IEv, C118825ig c118825ig, HTZ htz, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0) {
        C29003Dkt c29003Dkt;
        C48M c48m;
        AvatarRetextureSparkPreviewController avatarRetextureSparkPreviewController;
        R5U r5uA00;
        P3F p3f;
        P3F p3f2;
        P3F p3f3;
        P3F p3f4;
        P3F p3fA00;
        P3F p3f5;
        boolean z;
        C38286IEv c38286IEv2;
        Map map;
        boolean z2;
        C38286IEv c38286IEv3;
        String str;
        boolean z3;
        Object obj = frameLayout;
        C118825ig c118825ig2 = c118825ig;
        HTZ htz2 = htz;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        C38286IEv c38286IEv4 = c38286IEv;
        if (C29003Dkt.A00(0, interfaceC09350Kg)) {
            c29003Dkt = (C29003Dkt) interfaceC09350Kg;
            int i = c29003Dkt.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29003Dkt.A00 = i - Integer.MIN_VALUE;
            } else {
                c29003Dkt = new C29003Dkt(this, interfaceC09350Kg, 0);
            }
        }
        Object obj2 = c29003Dkt.A09;
        C0AY c0ay = C0AY.A02;
        int i2 = c29003Dkt.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj2);
                if (!this.A05) {
                    this.A03 = htz2.AnO(40);
                    c48m = this.A04;
                    c29003Dkt.A01 = this;
                    c29003Dkt.A02 = obj;
                    c29003Dkt.A03 = c118825ig2;
                    c29003Dkt.A04 = htz2;
                    c29003Dkt.A05 = c4d0;
                    c29003Dkt.A06 = lifecycleOwner2;
                    c29003Dkt.A07 = c38286IEv4;
                    c29003Dkt.A08 = c48m;
                    c29003Dkt.A00 = 1;
                    if (c48m.Bej(c29003Dkt) == c0ay) {
                        return c0ay;
                    }
                    avatarRetextureSparkPreviewController = this;
                }
                return C0Es.A00;
            }
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c29003Dkt.A08;
            c38286IEv4 = (C38286IEv) c29003Dkt.A07;
            lifecycleOwner2 = (LifecycleOwner) c29003Dkt.A06;
            htz2 = (HTZ) c29003Dkt.A04;
            c118825ig2 = (C118825ig) c29003Dkt.A03;
            obj = c29003Dkt.A02;
            avatarRetextureSparkPreviewController = (AvatarRetextureSparkPreviewController) c29003Dkt.A01;
            C0AX.A01(obj2);
            avatarRetextureSparkPreviewController.A05 = true;
            String str2 = R34.A03;
            C53460QIj c53460QIj = new C53460QIj(avatarRetextureSparkPreviewController, c118825ig2, htz2);
            R34 r34 = new R34();
            r34.A02 = c53460QIj;
            QN8 qn8 = new QN8();
            r34.A01 = qn8;
            r34.A00 = new C51698OyQ(r34, qn8);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            avatarRetextureSparkPreviewController.A00 = r34;
            Lifecycle lifecycle = lifecycleOwner2.getLifecycle();
            C54189Qxv c54189Qxv = avatarRetextureSparkPreviewController.A02;
            lifecycle.addObserver(c54189Qxv);
            Context context = c118825ig2.A00;
            C24750yX.A0C(context);
            R34 r342 = avatarRetextureSparkPreviewController.A00;
            if (r342 == null) {
                C24750yX.A0O("platformEventsController");
                throw C0RU.createAndThrow();
            }
            C24750yX.A0G(obj, 1);
            C174978Eu c174978EuA00 = c54189Qxv.A03.A00(context, "gen_ai_retexture");
            C52944Pw6 c52944Pw6 = c54189Qxv.A02;
            FbUserSession fbUserSession = c54189Qxv.A00;
            P1t p1t = new P1t();
            C51707Oya c51707Oya = C51707Oya.A00;
            C51698OyQ c51698OyQ = r342.A00;
            C18O.A1L(fbUserSession, 0, c51707Oya);
            C24750yX.A0G(c51698OyQ, 4);
            QOQ qoq = new QOQ(context, fbUserSession, c52944Pw6, c51698OyQ, c51707Oya, p1t, "gen_ai_retexture");
            NiS niS = (NiS) AbstractC29061Hl.A06(fbUserSession, 131779);
            List listA1H = AbstractC16250gj.A1H(new R2M(), new R2N(context));
            C24750yX.A0K(listA1H, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.cameracore.litecamera.LiteCameraComponentProvider<com.facebook.onecamera.corecomponents.CoreComponent>>");
            C24750yX.A0G(c174978EuA00, 1);
            C24750yX.A0G(niS, 2);
            R2Y r2y = new R2Y();
            r2y.A02 = c174978EuA00;
            r2y.A00 = niS;
            r2y.A01 = qoq;
            r2y.A03 = listA1H;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            HashMap mapA0w = AnonymousClass001.A0w();
            C52945Pw7 c52945Pw7 = QH1.A03;
            mapA0w.put(c52945Pw7, context);
            C52945Pw7 c52945Pw72 = QH1.A0A;
            mapA0w.put(c52945Pw72, "gen_ai_retexture");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C52945Pw7 c52945Pw73 = InterfaceC56051Ruz.A01;
            C24750yX.A0G(c52945Pw73, 0);
            mapA0w.put(c52945Pw73, r2y);
            C52945Pw7 c52945Pw74 = QH1.A0D;
            C24750yX.A0G(c52945Pw74, 0);
            mapA0w.put(c52945Pw74, obj);
            C52945Pw7 c52945Pw75 = QH1.A0C;
            C24750yX.A0G(c52945Pw75, 0);
            mapA0w.put(c52945Pw75, 0);
            QH1 qh1 = new QH1();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            qh1.A00 = mapA0w2;
            mapA0w2.putAll(mapA0w);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C52730PsO c52730PsO = new C52730PsO();
            c52730PsO.A0C = qh1;
            QJU qju = new QJU();
            qju.A03 = false;
            qju.A02 = false;
            qju.A00 = false;
            qju.A01 = false;
            c52730PsO.A05 = qju;
            QN8 qn82 = new QN8();
            c52730PsO.A0F = qn82;
            String str3 = (String) AbstractC50866Og1.A0n(qh1, c52945Pw72);
            c52730PsO.A0L = str3;
            QOQ qoq2 = (QOQ) AbstractC50866Og1.A0n(qh1, QH1.A04);
            c52730PsO.A0B = qoq2;
            C174978Eu c174978Eu = (C174978Eu) AbstractC50866Og1.A0n(qh1, QH1.A0B);
            c52730PsO.A0G = c174978Eu;
            C24750yX.A0G(c52945Pw74, 0);
            if (qh1.A00.containsKey(c52945Pw74)) {
                c52730PsO.A04 = (ViewGroup) qh1.A00.get(c52945Pw74);
            } else {
                c52730PsO.A04 = null;
            }
            C52945Pw7 c52945Pw76 = QH1.A01;
            C24750yX.A0G(c52945Pw76, 0);
            if (qh1.A00.containsKey(c52945Pw76)) {
                c52730PsO.A00 = AnonymousClass001.A01(qh1.A00.get(c52945Pw76));
            }
            if (qh1.A00.containsKey(c52945Pw75)) {
                c52730PsO.A01 = AnonymousClass001.A01(qh1.A00.get(c52945Pw75));
            }
            C24750yX.A0G(c52945Pw73, 0);
            if (qh1.A00.containsKey(c52945Pw73)) {
                InterfaceC56051Ruz interfaceC56051Ruz = (InterfaceC56051Ruz) qh1.A00.get(c52945Pw73);
                Context context2 = (Context) AbstractC50866Og1.A0n(qh1, c52945Pw7);
                R2Y r2y2 = (R2Y) interfaceC56051Ruz;
                C24750yX.A0G(context2, 0);
                C24750yX.A0G(str3, 1);
                QMV qmv = new QMV(str3);
                List list = r2y2.A03;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                r5uA00 = new R5U(context2, new QWL(qmv));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    r5uA00.A02((InterfaceC55689Rmq) ((InterfaceC55625Rln) it2.next()).AJD(r5uA00));
                }
                r5uA00.A02(new P35(r5uA00));
                r5uA00.A01(new C51678OxX(r5uA00), L6K.A00);
                p3f = InterfaceC56152Rwr.A00;
                r5uA00.A01(new C51775P2g(r5uA00, false, true), p3f);
                p3f2 = InterfaceC56151Rwq.A00;
                r5uA00.A01(new C51672OxP(r5uA00, false), p3f2);
                p3f3 = InterfaceC56149Rwo.A01;
                r5uA00.A01(new C51665OxI(r5uA00), p3f3);
                C51773P2e c51773P2e = new C51773P2e(r5uA00);
                c51773P2e.D5E(30);
                p3f4 = InterfaceC56145Rwk.A00;
                r5uA00.A01(c51773P2e, p3f4);
                r5uA00.A01(new P2W(r5uA00), InterfaceC56130RwV.A00);
                p3fA00 = C51769P2a.A00(r5uA00, new C51775P2g(r5uA00, false, true), p3f);
                p3f5 = InterfaceC56142Rwh.A01;
                r5uA00.A01(new C51661OxE(r5uA00), p3f5);
                P3F p3f6 = InterfaceC56129RwU.A00;
                OxR oxR = new OxR(r5uA00);
                QYK qyk = (QYK) oxR.A0A(InterfaceC56062RvB.A00, new QYK());
                oxR.A04 = qyk;
                oxR.A08 = AbstractC50863Ofy.A0U();
                oxR.A02 = new QEK(oxR);
                oxR.A05 = new C54453R6m(oxR, 4);
                Handler handlerAqv = (Handler) r5uA00.Afr(InterfaceC56062RvB.A0J);
                if (handlerAqv == null) {
                    handlerAqv = ((InterfaceC56157Rww) ((R5S) oxR).A00.AfK(InterfaceC56157Rww.A00)).Aqv("Lite-SurfacePipe-Thread");
                    C24750yX.A0C(handlerAqv);
                }
                oxR.A01 = handlerAqv;
                boolean zA09 = R5S.A09(oxR, InterfaceC56057Rv5.A02, false);
                C53874Qhl c53874Qhl = new C53874Qhl();
                c53874Qhl.A04 = AbstractC36435HSq.A0f();
                c53874Qhl.A03 = AbstractC36435HSq.A0f();
                c53874Qhl.A09 = AnonymousClass001.A0w();
                c53874Qhl.A0A = AnonymousClass001.A0w();
                c53874Qhl.A05 = AbstractC36435HSq.A0f();
                c53874Qhl.A07 = r5uA00;
                c53874Qhl.A02 = handlerAqv;
                c53874Qhl.A08 = qyk;
                c53874Qhl.A0B = zA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                oxR.A03 = c53874Qhl;
                if (R5S.A09(oxR, InterfaceC56057Rv5.A00, false)) {
                    C54457R6q c54457R6q = new C54457R6q(handlerAqv);
                    oxR.A07 = c54457R6q;
                    c54457R6q.D5F(30);
                }
                oxR.A0C = R5S.A09(oxR, InterfaceC56057Rv5.A01, false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                r5uA00.A01(oxR, p3f6);
                c174978Eu = r2y2.A02;
                A00(r2y2.A00, r5uA00, r2y2.A01, new QN8(), c174978Eu);
                r5uA00.A01(new C51664OxH(r5uA00), InterfaceC56150Rwp.A04);
                C90R c90r = new C90R();
                c90r.A00 = r5uA00;
                r5uA00.A02(c90r);
            } else {
                Context context3 = (Context) AbstractC50866Og1.A0n(qh1, c52945Pw7);
                InterfaceC55856Rr9 interfaceC55856Rr9 = (InterfaceC55856Rr9) AbstractC50866Og1.A0n(qh1, QH1.A06);
                List list2 = (List) AbstractC50866Og1.A0n(qh1, QH1.A02);
                C24750yX.A0G(context3, 0);
                C24750yX.A0G(str3, 1);
                C18O.A1L(c174978Eu, 2, interfaceC55856Rr9);
                C18O.A1O(qoq2, 4, list2);
                QMV qmv2 = new QMV(str3);
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    it3.next();
                }
                r5uA00 = P35.A00(context3, qmv2);
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    r5uA00.A02((InterfaceC55689Rmq) ((InterfaceC55625Rln) it4.next()).AJD(r5uA00));
                }
                r5uA00.A01(new C51678OxX(r5uA00), L6K.A00);
                r5uA00.A01(new P2W(r5uA00), InterfaceC56130RwV.A00);
                p3f = InterfaceC56152Rwr.A00;
                r5uA00.A01(new C51775P2g(r5uA00, false, true), p3f);
                p3f2 = InterfaceC56151Rwq.A00;
                r5uA00.A01(new C51672OxP(r5uA00, false), p3f2);
                p3f3 = InterfaceC56149Rwo.A01;
                r5uA00.A01(new C51665OxI(r5uA00), p3f3);
                C51773P2e c51773P2e2 = new C51773P2e(r5uA00);
                c51773P2e2.D5E(30);
                p3f4 = InterfaceC56145Rwk.A00;
                p3fA00 = C51769P2a.A00(r5uA00, c51773P2e2, p3f4);
                r5uA00.A01(new C51667OxK(r5uA00), L6J.A01);
                r5uA00.A01(new C51671OxO(r5uA00), InterfaceC56147Rwm.A00);
                r5uA00.A01(new P2V(r5uA00), L6I.A00);
                r5uA00.A01(new C51668OxL(r5uA00), InterfaceC56140Rwf.A00);
                p3f5 = InterfaceC56142Rwh.A01;
                r5uA00.A01(new C51661OxE(r5uA00), p3f5);
                A00(interfaceC55856Rr9, r5uA00, qoq2, qn82, c174978Eu);
                r5uA00.A01(new C51664OxH(r5uA00), InterfaceC56150Rwp.A04);
            }
            ((InterfaceC56148Rwn) r5uA00.AfJ(p3fA00)).CzT(c174978Eu);
            c52730PsO.A09 = r5uA00;
            R7L r7l = new R7L(r5uA00);
            c52730PsO.A08 = r7l;
            c52730PsO.A0J = (InterfaceC56152Rwr) c52730PsO.A09.AfJ(p3f);
            c52730PsO.A0H = (InterfaceC56151Rwq) c52730PsO.A09.AfJ(p3f2);
            c52730PsO.A0A = (InterfaceC56149Rwo) c52730PsO.A09.AfJ(p3f3);
            c52730PsO.A06 = (InterfaceC56142Rwh) c52730PsO.A09.AfJ(p3f5);
            c52730PsO.A07 = (InterfaceC56148Rwn) c52730PsO.A09.AfJ(p3fA00);
            c52730PsO.A0I = ((InterfaceC56145Rwk) c52730PsO.A09.AfJ(p3f4)).B9a();
            C52945Pw7 c52945Pw77 = QH1.A08;
            C24750yX.A0G(c52945Pw77, 0);
            if (qh1.A00.containsKey(c52945Pw77)) {
                qju.A02 = AnonymousClass001.A1U(qh1.A00.get(c52945Pw77));
            }
            C52945Pw7 c52945Pw78 = QH1.A05;
            C24750yX.A0G(c52945Pw78, 0);
            if (qh1.A00.containsKey(c52945Pw78)) {
                qju.A00 = AnonymousClass001.A1U(qh1.A00.get(c52945Pw78));
            }
            C52945Pw7 c52945Pw79 = QH1.A07;
            C24750yX.A0G(c52945Pw79, 0);
            if (qh1.A00.containsKey(c52945Pw79)) {
                qju.A01 = AnonymousClass001.A1U(qh1.A00.get(c52945Pw79));
            }
            ViewGroup viewGroup = c52730PsO.A04;
            if (viewGroup != null) {
                View viewB7A = c52730PsO.A0H.B7A();
                C24750yX.A0C(viewB7A);
                viewGroup.addView(viewB7A);
            } else {
                QH1 qh12 = c52730PsO.A0C;
                C52945Pw7 c52945Pw710 = QH1.A09;
                C24750yX.A0G(c52945Pw710, 0);
                if (qh12.A00.containsKey(c52945Pw710)) {
                    c52730PsO.A0C.A00.get(c52945Pw710);
                    throw AnonymousClass001.A0R("getWidth");
                }
            }
            r7l.A07(c52730PsO.A00);
            if (c52730PsO.A01 == 0) {
                R7L.A00(r7l).enable(false);
            }
            c52730PsO.A0K = new C54453R6m(c52730PsO, 5);
            c52730PsO.A0D = new R2H(c52730PsO);
            c52730PsO.A0E = new R31(c52730PsO);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54189Qxv.A04 = c52730PsO;
            R7L r7l2 = c52730PsO.A08;
            r7l2.resume();
            int i3 = c52730PsO.A01;
            if (i3 == 0) {
                c52730PsO.A0H.A7M(c52730PsO.A0K);
            } else if (i3 == 1) {
                r7l2.A0A(c52730PsO.A0D);
            }
            String strA0k = C18O.A0k(C1CO.A08(), 36885003044390477L);
            if (AbstractC18130li.A0Q(strA0k)) {
                C18960nH.A0E("MsgrRichAvatarRetextureViewHandler", "EffectId cannot be blank!");
            } else {
                C52730PsO c52730PsO2 = c54189Qxv.A04;
                if (c52730PsO2 != null) {
                    D51 d51 = c54189Qxv.A01;
                    C24750yX.A0G(d51, 2);
                    d51.A01(strA0k);
                    d51.A00(c52730PsO2.A0E, c52730PsO2.A0L);
                }
            }
            C38286IEv c38286IEv5 = avatarRetextureSparkPreviewController.A01;
            String str4 = c38286IEv4.A00;
            if (C24750yX.areEqual(str4, c38286IEv5 != null ? c38286IEv5.A00 : null) || AbstractC18130li.A0Q(str4)) {
                if (C24750yX.areEqual(c38286IEv4.A01, c38286IEv5 != null ? c38286IEv5.A01 : null) || AbstractC18130li.A0Q(c38286IEv4.A02)) {
                    z = false;
                    if (z) {
                        R34 r343 = avatarRetextureSparkPreviewController.A00;
                        if (r343 == null) {
                            C24750yX.A0O("platformEventsController");
                            throw C0RU.createAndThrow();
                        }
                        String str5 = c38286IEv4.A00;
                        String str6 = c38286IEv4.A01;
                        C24750yX.A0G(str5, 0);
                        C24750yX.A0G(str6, 1);
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("url", str6);
                        jSONObjectA15.put("blockId", str5);
                        A01(r343, "loadExternalTemplate", jSONObjectA15);
                    }
                    c38286IEv2 = avatarRetextureSparkPreviewController.A01;
                    map = c38286IEv4.A05;
                    if (C24750yX.areEqual(map, c38286IEv2 == null ? c38286IEv2.A05 : null)) {
                        z2 = map.isEmpty() ? false : true;
                        if (z2) {
                            R34 r344 = avatarRetextureSparkPreviewController.A00;
                            if (r344 == null) {
                                C24750yX.A0O("platformEventsController");
                                throw C0RU.createAndThrow();
                            }
                            Map map2 = c38286IEv4.A05;
                            C24750yX.A0G(map2, 0);
                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                            Iterator itA12 = AnonymousClass001.A12(map2);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                jSONObjectA152.put(AnonymousClass001.A0j(entryA13), AnonymousClass001.A1U(entryA13.getValue()));
                            }
                            A01(r344, "showTutorial", jSONObjectA152);
                        }
                        c38286IEv3 = avatarRetextureSparkPreviewController.A01;
                        str = c38286IEv4.A04;
                        if (C24750yX.areEqual(str, c38286IEv3 == null ? c38286IEv3.A04 : null)) {
                            z3 = AbstractC18130li.A0Q(str) ? false : true;
                            if (z3) {
                                R34 r345 = avatarRetextureSparkPreviewController.A00;
                                if (r345 == null) {
                                    C24750yX.A0O("platformEventsController");
                                    throw C0RU.createAndThrow();
                                }
                                String str7 = c38286IEv4.A04;
                                C24750yX.A0G(str7, 0);
                                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                                jSONObjectA153.put("mode", str7);
                                A01(r345, "theme", jSONObjectA153);
                            }
                        } else {
                            if (z3) {
                            }
                        }
                    } else {
                        if (z2) {
                        }
                        c38286IEv3 = avatarRetextureSparkPreviewController.A01;
                        str = c38286IEv4.A04;
                        if (C24750yX.areEqual(str, c38286IEv3 == null ? c38286IEv3.A04 : null)) {
                        }
                    }
                    return C0Es.A00;
                }
            }
            z = true;
            if (z) {
            }
            c38286IEv2 = avatarRetextureSparkPreviewController.A01;
            map = c38286IEv4.A05;
            if (C24750yX.areEqual(map, c38286IEv2 == null ? c38286IEv2.A05 : null)) {
            }
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }
}
