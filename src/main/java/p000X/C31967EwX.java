package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.listitemtilerenderer.AggregateMessageRequestJewelListItemTileRenderer;
import com.facebook.messaging.inbox.jewel.plugins.privacycheckup.listitemtilerenderer.PrivacyCheckupJewelListItemTileRenderer;
import com.facebook.messaging.inbox.jewel.plugins.securityalert.listitemtilerenderer.SecurityAlertJewelListItemTileRenderer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwX */
/* loaded from: classes7.dex */
public final class C31967EwX extends C1H4 {
    public final int A00;
    public final C5qI A01;
    public final EnumC25962CLi A02;
    public final C26911Cla A03;
    public final MigColorScheme A04;
    public final FbUserSession A05;

    public C31967EwX(FbUserSession fbUserSession, C5qI c5qI, EnumC25962CLi enumC25962CLi, C26911Cla c26911Cla, MigColorScheme migColorScheme, int i) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, enumC25962CLi);
        C24750yX.A0G(c26911Cla, 6);
        this.A05 = fbUserSession;
        this.A04 = migColorScheme;
        this.A01 = c5qI;
        this.A02 = enumC25962CLi;
        this.A00 = i;
        this.A03 = c26911Cla;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x00c7 A[Catch: Exception -> 0x00cc, all -> 0x00d2, TryCatch #3 {Exception -> 0x00cc, blocks: (B:173:0x007d, B:175:0x0081, B:177:0x0087, B:185:0x00a1, B:187:0x00b4, B:189:0x00c2, B:191:0x00c9, B:190:0x00c7, B:178:0x008c, B:180:0x0092, B:182:0x0096, B:183:0x009b), top: B:321:0x007d, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x00e6 A[Catch: all -> 0x0416, TRY_LEAVE, TryCatch #5 {all -> 0x0416, blocks: (B:170:0x0068, B:172:0x006d, B:188:0x00c0, B:199:0x00dd, B:196:0x00d3, B:289:0x02ed, B:290:0x02f0, B:200:0x00e0, B:202:0x00e6, B:280:0x02d0, B:282:0x02d8, B:286:0x02e2, B:204:0x0126, B:206:0x012a, B:222:0x017d, B:233:0x0198, B:230:0x018e, B:234:0x019b, B:236:0x019f, B:238:0x01dd, B:241:0x01e7, B:243:0x01eb, B:261:0x025f, B:272:0x027c, B:269:0x0270, B:273:0x027f, B:275:0x0283, B:277:0x02c7, B:203:0x00ee, B:284:0x02e0, B:237:0x01a7, B:276:0x028b, B:173:0x007d, B:175:0x0081, B:177:0x0087, B:185:0x00a1, B:187:0x00b4, B:189:0x00c2, B:191:0x00c9, B:190:0x00c7, B:178:0x008c, B:180:0x0092, B:182:0x0096, B:183:0x009b, B:193:0x00cd, B:194:0x00d1, B:207:0x0136, B:209:0x013a, B:211:0x0140, B:219:0x015a, B:221:0x016d, B:224:0x0182, B:225:0x0186, B:212:0x0145, B:214:0x014b, B:216:0x014f, B:217:0x0154, B:227:0x018a, B:228:0x018c, B:244:0x01fb, B:246:0x01ff, B:248:0x0205, B:256:0x021f, B:258:0x023e, B:260:0x024f, B:263:0x0264, B:264:0x0268, B:249:0x020a, B:251:0x0210, B:253:0x0214, B:254:0x0219, B:266:0x026c, B:267:0x026e), top: B:325:0x0068, inners: #0, #2, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0126 A[Catch: all -> 0x0416, TRY_ENTER, TryCatch #5 {all -> 0x0416, blocks: (B:170:0x0068, B:172:0x006d, B:188:0x00c0, B:199:0x00dd, B:196:0x00d3, B:289:0x02ed, B:290:0x02f0, B:200:0x00e0, B:202:0x00e6, B:280:0x02d0, B:282:0x02d8, B:286:0x02e2, B:204:0x0126, B:206:0x012a, B:222:0x017d, B:233:0x0198, B:230:0x018e, B:234:0x019b, B:236:0x019f, B:238:0x01dd, B:241:0x01e7, B:243:0x01eb, B:261:0x025f, B:272:0x027c, B:269:0x0270, B:273:0x027f, B:275:0x0283, B:277:0x02c7, B:203:0x00ee, B:284:0x02e0, B:237:0x01a7, B:276:0x028b, B:173:0x007d, B:175:0x0081, B:177:0x0087, B:185:0x00a1, B:187:0x00b4, B:189:0x00c2, B:191:0x00c9, B:190:0x00c7, B:178:0x008c, B:180:0x0092, B:182:0x0096, B:183:0x009b, B:193:0x00cd, B:194:0x00d1, B:207:0x0136, B:209:0x013a, B:211:0x0140, B:219:0x015a, B:221:0x016d, B:224:0x0182, B:225:0x0186, B:212:0x0145, B:214:0x014b, B:216:0x014f, B:217:0x0154, B:227:0x018a, B:228:0x018c, B:244:0x01fb, B:246:0x01ff, B:248:0x0205, B:256:0x021f, B:258:0x023e, B:260:0x024f, B:263:0x0264, B:264:0x0268, B:249:0x020a, B:251:0x0210, B:253:0x0214, B:254:0x0219, B:266:0x026c, B:267:0x026e), top: B:325:0x0068, inners: #0, #2, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x019f A[Catch: all -> 0x0416, TRY_LEAVE, TryCatch #5 {all -> 0x0416, blocks: (B:170:0x0068, B:172:0x006d, B:188:0x00c0, B:199:0x00dd, B:196:0x00d3, B:289:0x02ed, B:290:0x02f0, B:200:0x00e0, B:202:0x00e6, B:280:0x02d0, B:282:0x02d8, B:286:0x02e2, B:204:0x0126, B:206:0x012a, B:222:0x017d, B:233:0x0198, B:230:0x018e, B:234:0x019b, B:236:0x019f, B:238:0x01dd, B:241:0x01e7, B:243:0x01eb, B:261:0x025f, B:272:0x027c, B:269:0x0270, B:273:0x027f, B:275:0x0283, B:277:0x02c7, B:203:0x00ee, B:284:0x02e0, B:237:0x01a7, B:276:0x028b, B:173:0x007d, B:175:0x0081, B:177:0x0087, B:185:0x00a1, B:187:0x00b4, B:189:0x00c2, B:191:0x00c9, B:190:0x00c7, B:178:0x008c, B:180:0x0092, B:182:0x0096, B:183:0x009b, B:193:0x00cd, B:194:0x00d1, B:207:0x0136, B:209:0x013a, B:211:0x0140, B:219:0x015a, B:221:0x016d, B:224:0x0182, B:225:0x0186, B:212:0x0145, B:214:0x014b, B:216:0x014f, B:217:0x0154, B:227:0x018a, B:228:0x018c, B:244:0x01fb, B:246:0x01ff, B:248:0x0205, B:256:0x021f, B:258:0x023e, B:260:0x024f, B:263:0x0264, B:264:0x0268, B:249:0x020a, B:251:0x0210, B:253:0x0214, B:254:0x0219, B:266:0x026c, B:267:0x026e), top: B:325:0x0068, inners: #0, #2, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01e7 A[Catch: all -> 0x0416, TryCatch #5 {all -> 0x0416, blocks: (B:170:0x0068, B:172:0x006d, B:188:0x00c0, B:199:0x00dd, B:196:0x00d3, B:289:0x02ed, B:290:0x02f0, B:200:0x00e0, B:202:0x00e6, B:280:0x02d0, B:282:0x02d8, B:286:0x02e2, B:204:0x0126, B:206:0x012a, B:222:0x017d, B:233:0x0198, B:230:0x018e, B:234:0x019b, B:236:0x019f, B:238:0x01dd, B:241:0x01e7, B:243:0x01eb, B:261:0x025f, B:272:0x027c, B:269:0x0270, B:273:0x027f, B:275:0x0283, B:277:0x02c7, B:203:0x00ee, B:284:0x02e0, B:237:0x01a7, B:276:0x028b, B:173:0x007d, B:175:0x0081, B:177:0x0087, B:185:0x00a1, B:187:0x00b4, B:189:0x00c2, B:191:0x00c9, B:190:0x00c7, B:178:0x008c, B:180:0x0092, B:182:0x0096, B:183:0x009b, B:193:0x00cd, B:194:0x00d1, B:207:0x0136, B:209:0x013a, B:211:0x0140, B:219:0x015a, B:221:0x016d, B:224:0x0182, B:225:0x0186, B:212:0x0145, B:214:0x014b, B:216:0x014f, B:217:0x0154, B:227:0x018a, B:228:0x018c, B:244:0x01fb, B:246:0x01ff, B:248:0x0205, B:256:0x021f, B:258:0x023e, B:260:0x024f, B:263:0x0264, B:264:0x0268, B:249:0x020a, B:251:0x0210, B:253:0x0214, B:254:0x0219, B:266:0x026c, B:267:0x026e), top: B:325:0x0068, inners: #0, #2, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0410  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        E7D e7dA00;
        long j2;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        C29T c29t;
        C29V c29v;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU3;
        C24750yX.A0G(c479229a, 0);
        C2J4.A00(c479229a, HJO.A00, new Object[0]);
        C78543ks c78543ks = (C78543ks) C2J4.A00(c479229a, HJN.A00, new Object[0]);
        C51182Of c51182Of = (C51182Of) C2J4.A00(c479229a, HJP.A00, new Object[0]);
        C41681s6 c41681s6 = c479229a.A06;
        C58H c58hA05 = C58G.A05(c41681s6);
        FbUserSession fbUserSession = this.A05;
        Context contextA00 = C41681s6.A00(c41681s6);
        ImmutableList.Builder builder = ImmutableList.builder();
        C5CF c5cf = C5CF.A0A;
        LinkedList linkedListA11 = C18N.A11();
        C5qI c5qI = this.A01;
        long j3 = Long.parseLong(c5qI.A0A);
        MigColorScheme migColorScheme = this.A04;
        C33652FtG c33652FtG = (C33652FtG) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_listitemtilerenderer_JewelListItemTileRendererInterfaceSpec", "All", new Object[]{fbUserSession, contextA00, migColorScheme, c5qI});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C32821Fcj c32821Fcj = c33652FtG.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32821Fcj.A07;
        c1ye.A05("messaging.inbox.jewel.listitemtilerenderer.JewelListItemTileRendererInterfaceSpec", "render");
        try {
            if (c32821Fcj.A0B != null) {
                obj = c32821Fcj.A0B;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                C1083956z c1083956zA00 = AbstractC1083856y.A00(c5qI.A05);
                if (c5qI.A02()) {
                }
                C109935Dk c109935DkA00 = C7UQ.A00(c29v, c29t, c5qI.A03, c78543ks.A0U(C0RG.A0j, AbstractC93734aB.A07(c5qI.A06)), 2, c5qI.A02());
                if (c5qI.A02()) {
                }
                C79793nF c79793nF = C79793nF.A02;
                C5CH c5ch = C5CH.A05;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                int i2 = C2IH.A07.textSizeSp;
                int iB7S = migColorScheme.B7S();
                if (!c5qI.A02()) {
                }
                C24750yX.A0C(contextA00);
                C5CG c5cg = new C5CG(c2i4.A00(contextA00), alignment, i2, iB7S, 1, true);
                C24750yX.A0B(c5ch);
                C5CF c5cf2 = new C5CF(c5cg, c5ch, c79793nF, 56, 16, 16, 16, 16, 16, 0);
                linkedListA11.add(C57A.A09.A00(new C58984TgD(this, 1), new DRV(this, 2)));
                linkedListA11.add(new C5E8(new DRX(this, 0)));
                c58hA05.A2P(C5CK.A00(c1083956zA00, c109935DkA00, e7dA00, c5cf2, builder, null, linkedListA11, j3));
                return c58hA05.A2N();
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = c32821Fcj.A07;
            String strA00 = AbstractC165597oP.A00(169);
            c1ye2.A02("messaging.inbox.jewel.securityalert.listitemtilerenderer.SecurityAlertJewelListItemTileRenderer");
            try {
                try {
                    C4H2 c4h2 = c32821Fcj.A02;
                    if (c4h2 == null || (boolBZU3 = c4h2.BZU(strA00)) == null) {
                        int i3 = C1Y5.A00;
                        zA003 = (AbstractC33584Fs2.A00 != i3 || (bool3 = AbstractC33584Fs2.A01) == null) ? AbstractC33584Fs2.A00(c1ye2, atomicIntegerA15, i3) : bool3.booleanValue();
                    } else {
                        zA003 = boolBZU3.booleanValue();
                    }
                    if (zA003) {
                        C5qI c5qI2 = c32821Fcj.A03;
                        C24750yX.A0G(c5qI2, 0);
                        if (C24750yX.areEqual(c5qI2.A04, AbstractC93724aA.A00(179))) {
                            MigColorScheme migColorScheme2 = c32821Fcj.A08;
                            C24750yX.A0G(migColorScheme2, 1);
                            SecurityAlertJewelListItemTileRenderer securityAlertJewelListItemTileRenderer = new SecurityAlertJewelListItemTileRenderer();
                            securityAlertJewelListItemTileRenderer.A00 = migColorScheme2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c32821Fcj.A06 = securityAlertJewelListItemTileRenderer;
                            obj5 = C1Y5.A02;
                        } else {
                            obj5 = C1Y5.A03;
                        }
                        c32821Fcj.A0B = obj5;
                        C18P.A17(c1ye2);
                        obj = c32821Fcj.A0B;
                        obj2 = C1Y5.A03;
                        try {
                            try {
                                if (obj == obj2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.inbox.jewel.securityalert.listitemtilerenderer.SecurityAlertJewelListItemTileRenderer", "render");
                                    SecurityAlertJewelListItemTileRenderer securityAlertJewelListItemTileRenderer2 = c32821Fcj.A06;
                                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                    ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
                                    Paint paint = shapeDrawableA0G.getPaint();
                                    MigColorScheme migColorScheme3 = securityAlertJewelListItemTileRenderer2.A00;
                                    paint.setColor(migColorScheme3.B7V());
                                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawableA0G, AbstractC22356AkH.A09(EnumC34131dQ.A4V, c45761zkA0O, migColorScheme3)});
                                    layerDrawable.setLayerInset(1, 12, 12, 12, 12);
                                    e7dA00 = C158027b5.A01(layerDrawable, "", 0, 0);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (c32821Fcj.A09 == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye3 = c32821Fcj.A07;
                                    c1ye3.A02("messaging.inbox.jewel.aggregatemessagerequest.listitemtilerenderer.AggregateMessageRequestJewelListItemTileRenderer");
                                    try {
                                        try {
                                            C4H2 c4h22 = c32821Fcj.A02;
                                            if (c4h22 == null || (boolBZU2 = c4h22.BZU("com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.InboxJewelAggregatemessagerequestKillSwitch")) == null) {
                                                int i4 = C1Y5.A00;
                                                zA002 = (AbstractC33583Fs1.A00 != i4 || (bool2 = AbstractC33583Fs1.A01) == null) ? AbstractC33583Fs1.A00(c1ye3, atomicIntegerA15, i4) : bool2.booleanValue();
                                            } else {
                                                zA002 = boolBZU2.booleanValue();
                                            }
                                            if (zA002) {
                                                C5qI c5qI3 = c32821Fcj.A03;
                                                C24750yX.A0G(c5qI3, 0);
                                                if (C24750yX.areEqual(c5qI3.A04, AbstractC93724aA.A00(121))) {
                                                    FbUserSession fbUserSession2 = c32821Fcj.A01;
                                                    MigColorScheme migColorScheme4 = c32821Fcj.A08;
                                                    C24750yX.A0H(fbUserSession2, 1, migColorScheme4);
                                                    AggregateMessageRequestJewelListItemTileRenderer aggregateMessageRequestJewelListItemTileRenderer = new AggregateMessageRequestJewelListItemTileRenderer();
                                                    aggregateMessageRequestJewelListItemTileRenderer.A00 = fbUserSession2;
                                                    aggregateMessageRequestJewelListItemTileRenderer.A01 = migColorScheme4;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c32821Fcj.A04 = aggregateMessageRequestJewelListItemTileRenderer;
                                                    obj4 = C1Y5.A02;
                                                } else {
                                                    obj4 = obj2;
                                                }
                                                c32821Fcj.A09 = obj4;
                                                C18P.A17(c1ye3);
                                                if (c32821Fcj.A09 == obj2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.inbox.jewel.aggregatemessagerequest.listitemtilerenderer.AggregateMessageRequestJewelListItemTileRenderer", "render");
                                                    AggregateMessageRequestJewelListItemTileRenderer aggregateMessageRequestJewelListItemTileRenderer2 = c32821Fcj.A04;
                                                    C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                                                    ShapeDrawable shapeDrawableA0G2 = AbstractC22358AkJ.A0G();
                                                    Paint paint2 = shapeDrawableA0G2.getPaint();
                                                    MigColorScheme migColorScheme5 = aggregateMessageRequestJewelListItemTileRenderer2.A01;
                                                    paint2.setColor(migColorScheme5.B7V());
                                                    LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{shapeDrawableA0G2, AbstractC22356AkH.A09(EnumC34131dQ.A52, c45761zkA0O2, migColorScheme5)});
                                                    layerDrawable2.setLayerInset(1, 12, 12, 12, 12);
                                                    e7dA00 = C158027b5.A01(layerDrawable2, "", 0, 0);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    if (c32821Fcj.A0A == null) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye = c32821Fcj.A07;
                                                        String strA002 = AbstractC93724aA.A00(317);
                                                        c1ye.A02("messaging.inbox.jewel.privacycheckup.listitemtilerenderer.PrivacyCheckupJewelListItemTileRenderer");
                                                        try {
                                                            try {
                                                                C4H2 c4h23 = c32821Fcj.A02;
                                                                if (c4h23 == null || (boolBZU = c4h23.BZU(strA002)) == null) {
                                                                    int i5 = C1Y5.A00;
                                                                    zA00 = (AbstractC123225r7.A00 != i5 || (bool = AbstractC123225r7.A01) == null) ? AbstractC123225r7.A00(c1ye, atomicIntegerA15, i5) : bool.booleanValue();
                                                                } else {
                                                                    zA00 = boolBZU.booleanValue();
                                                                }
                                                                if (zA00) {
                                                                    C5qI c5qI4 = c32821Fcj.A03;
                                                                    FbUserSession fbUserSession3 = c32821Fcj.A01;
                                                                    C24750yX.A0G(c5qI4, 0);
                                                                    C24750yX.A0G(fbUserSession3, 1);
                                                                    C271918d c271918dA00 = C271918d.A00(68005);
                                                                    if (C24750yX.areEqual(c5qI4.A04, AbstractC93724aA.A00(184))) {
                                                                        if (C18N.A1V(C1DO.A0A, ECG.A0e(c271918dA00), 36324428208625205L)) {
                                                                            MigColorScheme migColorScheme6 = c32821Fcj.A08;
                                                                            Context context = c32821Fcj.A00;
                                                                            C24750yX.A0H(migColorScheme6, 1, context);
                                                                            PrivacyCheckupJewelListItemTileRenderer privacyCheckupJewelListItemTileRenderer = new PrivacyCheckupJewelListItemTileRenderer();
                                                                            privacyCheckupJewelListItemTileRenderer.A01 = migColorScheme6;
                                                                            privacyCheckupJewelListItemTileRenderer.A00 = context;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c32821Fcj.A05 = privacyCheckupJewelListItemTileRenderer;
                                                                            obj3 = C1Y5.A02;
                                                                        } else {
                                                                            obj3 = obj2;
                                                                        }
                                                                        c32821Fcj.A0A = obj3;
                                                                        C18P.A17(c1ye);
                                                                    }
                                                                }
                                                            } finally {
                                                                th = th;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                }
                                                                i = -1763805368;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        } catch (Exception e) {
                                                            c32821Fcj.A0A = obj2;
                                                            throw e;
                                                        }
                                                    }
                                                    if (c32821Fcj.A0A != obj2) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.inbox.jewel.privacycheckup.listitemtilerenderer.PrivacyCheckupJewelListItemTileRenderer", "render");
                                                        PrivacyCheckupJewelListItemTileRenderer privacyCheckupJewelListItemTileRenderer2 = c32821Fcj.A05;
                                                        C45761zk c45761zkA0O3 = AbstractC93754aD.A0O();
                                                        ShapeDrawable shapeDrawableA0G3 = AbstractC22358AkJ.A0G();
                                                        Paint paint3 = shapeDrawableA0G3.getPaint();
                                                        MigColorScheme migColorScheme7 = privacyCheckupJewelListItemTileRenderer2.A01;
                                                        paint3.setColor(migColorScheme7.B7V());
                                                        LayerDrawable layerDrawable3 = new LayerDrawable(new Drawable[]{shapeDrawableA0G3, AbstractC22356AkH.A09(EnumC34131dQ.A4P, c45761zkA0O3, migColorScheme7)});
                                                        layerDrawable3.setLayerInset(1, 12, 12, 12, 12);
                                                        e7dA00 = C158027b5.A01(layerDrawable3, privacyCheckupJewelListItemTileRenderer2.A00.getString(2132027448), 0, 0);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    } else {
                                                        c1ye.A00();
                                                        Uri uriA0F = AbstractC93734aB.A0F(c5qI.A0C);
                                                        String str = c5qI.A0D;
                                                        Uri uriA04 = null;
                                                        if (str != null && str.length() != 0) {
                                                            uriA04 = C0C4.A04(str);
                                                        }
                                                        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                                                        anonymousClass572.A02(migColorScheme);
                                                        C51162Od c51162Od = new C51162Od();
                                                        c51162Od.A06 = C18N.A0d(AbstractC16250gj.A1I(uriA0F, uriA04));
                                                        c51162Od.A03 = c51182Of;
                                                        anonymousClass572.A03(c51162Od.A00());
                                                        anonymousClass572.A01(AbstractC53282Ze.A0A);
                                                        anonymousClass572.A01 = c5qI.A08.intValue() == 1 ? EnumC53302Zg.ROUND_RECT : EnumC53302Zg.CIRCULAR;
                                                        e7dA00 = anonymousClass572.A00();
                                                    }
                                                }
                                            }
                                        } catch (Exception e2) {
                                            c32821Fcj.A09 = obj2;
                                            throw e2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye3.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else if (c32821Fcj.A09 == obj2) {
                                }
                                C1083956z c1083956zA002 = AbstractC1083856y.A00(c5qI.A05);
                                if (c5qI.A02()) {
                                    c29t = C29T.A02;
                                    c29v = C29V.A0B;
                                } else {
                                    c29t = C29T.A03;
                                    c29v = C29V.A09;
                                }
                                C109935Dk c109935DkA002 = C7UQ.A00(c29v, c29t, c5qI.A03, c78543ks.A0U(C0RG.A0j, AbstractC93734aB.A07(c5qI.A06)), 2, c5qI.A02());
                                if (c5qI.A02()) {
                                    C109295Ay c109295Ay = new C109295Ay();
                                    c109295Ay.A00 = migColorScheme;
                                    c109295Ay.A01 = 8;
                                    c109295Ay.A02 = "";
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c109295Ay);
                                }
                                C79793nF c79793nF2 = C79793nF.A02;
                                C5CH c5ch2 = C5CH.A05;
                                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                int i22 = C2IH.A07.textSizeSp;
                                int iB7S2 = migColorScheme.B7S();
                                C2I4 c2i4 = !c5qI.A02() ? C2I4.A02 : C2I4.A04;
                                C24750yX.A0C(contextA00);
                                C5CG c5cg2 = new C5CG(c2i4.A00(contextA00), alignment2, i22, iB7S2, 1, true);
                                C24750yX.A0B(c5ch2);
                                C5CF c5cf22 = new C5CF(c5cg2, c5ch2, c79793nF2, 56, 16, 16, 16, 16, 16, 0);
                                linkedListA11.add(C57A.A09.A00(new C58984TgD(this, 1), new DRV(this, 2)));
                                linkedListA11.add(new C5E8(new DRX(this, 0)));
                                c58hA05.A2P(C5CK.A00(c1083956zA002, c109935DkA002, e7dA00, c5cf22, builder, null, linkedListA11, j3));
                                return c58hA05.A2N();
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (!zA0F) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                } catch (Exception e4) {
                    c32821Fcj.A0B = C1Y5.A03;
                    throw e4;
                }
            } catch (Throwable th3) {
                th = th3;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
