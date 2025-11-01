package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.presence.api.model.Note;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.plugins.calllifecycle.multicall.MultiCallCallLifecycle;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.GenerateText2StickerParams;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeSendEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import com.facebook.xapp.messaging.composer.text.event.TextTabSelectedEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmH */
/* loaded from: classes6.dex */
public final class C22477AmH extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f942$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22477AmH(int i, Object obj, Object obj2) {
        super(1);
        this.f942$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static Object A00(Object obj, C22477AmH c22477AmH) throws Throwable {
        int i;
        C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
        C30030E5t c30030E5t = new C072509z() { // from class: X.E5t
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj2) {
                return AbstractC22355AkG.A0p(obj2);
            }
        };
        Object obj2 = c22477AmH.A00;
        Object obj3 = c22477AmH.A01;
        C44048Kpk c44048Kpk = new C44048Kpk(10, obj2, obj3);
        C02M.A05("SubscriptionInitializerV3.selectProperty", 140082819);
        try {
            C28344DVn c28344DVn = new C28344DVn(c44048Kpk, 3);
            C06A c06a = c189608wUA0T.A03;
            C06A c06aA08 = AbstractC22361AkM.A08(c189608wUA0T, c30030E5t, c28344DVn, (List) AbstractC165637oT.A0u(State.class, c06a));
            C02M.A00(1431138942);
            C30031E5u c30031E5u = new C072509z() { // from class: X.E5u
                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                public Object get(Object obj4) {
                    return Boolean.valueOf(((C189508wH) obj4).A02);
                }
            };
            C44048Kpk c44048Kpk2 = new C44048Kpk(11, obj2, obj3);
            C02M.A05("SubscriptionInitializerV3.selectProperty", 1680545008);
            try {
                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(C189508wH.class, c06a), c30031E5u, new C28344DVn(c44048Kpk2, 4), c06aA08);
                C02M.A00(692489688);
                AXC axc = AXC.A00;
                C44048Kpk c44048Kpk3 = new C44048Kpk(12, obj2, obj3);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1448635106);
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(C9v0.class, c06a), axc, new C28344DVn(c44048Kpk3, 5), c06aA08);
                    C02M.A00(-1820714908);
                    return C0Es.A00;
                } catch (Throwable th) {
                    th = th;
                    i = 741324931;
                    C02M.A00(i);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                i = 1787543911;
            }
        } catch (Throwable th3) {
            th = th3;
            i = -307090033;
        }
    }

    public static Object A01(Object obj, C22477AmH c22477AmH) {
        C32247F7y c32247F7y;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(mailboxNullable, 0);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs != null) {
            GzF gzF = (GzF) c22477AmH.A01;
            FbUserSession fbUserSession = (FbUserSession) c22477AmH.A00;
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                int integer = ecs.mResultSet.getInteger(i, 9);
                ecs.mResultSet.getLong(i, 1);
                String strA0o = AbstractC22357AkI.A0o(ecs, i);
                String string = ecs.mResultSet.getString(i, 13);
                String strA0s = AbstractC22356AkH.A0s(ecs.mResultSet, i, 0);
                long j = ecs.mResultSet.getLong(i, 10);
                long jA0A = 1000 * AbstractC93754aD.A0A(ecs.mResultSet.getNullableLong(i, 11));
                int integer2 = ecs.mResultSet.getInteger(i, 7);
                Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(i, 12);
                int integer3 = ecs.mResultSet.getInteger(i, 6);
                int integer4 = ecs.mResultSet.getInteger(i, 8);
                C24750yX.A0F(strA0o);
                arrayListA0v.add(GzF.A00(fbUserSession, gzF, nullableBoolean, strA0o, string, strA0s, integer, integer2, integer4, integer3, j, jA0A));
            }
            if (C18N.A04(ecs) > ((C51462Po) gzF.A02.A00.get()).A00() && (c32247F7y = gzF.A00) != null) {
                c32247F7y.A00(C28282DTc.A00, ((C51462Po) r3.get()).A00());
            }
        }
        return arrayListA0v;
    }

    public static Object A02(Object obj, C22477AmH c22477AmH) throws JSONException {
        boolean zA1U = AnonymousClass001.A1U(obj);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        boolean z = !zA1U;
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            if (boolValueOf == null) {
                AbstractC93734aB.A1Z("is_content_branding_enabled", jSONObject2);
            } else {
                jSONObject2.put("is_content_branding_enabled", z);
            }
        } catch (JSONException unused) {
        }
        try {
            jSONObject2.put("content_branding_option", EnumC25985CMf.PAID_PARTNERSHIP.toString());
        } catch (JSONException unused2) {
        }
        try {
            jSONObject.put("content_branding_metadata", jSONObject2);
        } catch (JSONException unused3) {
        }
        String string = jSONObject.getString("content_branding_metadata");
        C24653BjG c24653BjG = (C24653BjG) c22477AmH.A01;
        SJ0 sj0 = c24653BjG.A03;
        long j = c24653BjG.A01.A04;
        String str = ((AbstractC187088rA) ((C131016Ek) c24653BjG.A04).A00).A08;
        long jA00 = C273418w.A00((C273418w) c22477AmH.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = sj0.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C59050ThP(mailboxFutureImplA042, mailboxFutureImplA04, sj0, str, string, j, jA00))) {
            mailboxFutureImplA04.cancel(false);
            mailboxFutureImplA042.cancel(false);
        }
        return boolValueOf;
    }

    public static Object A03(Object obj, C22477AmH c22477AmH) {
        C120955my c120955my = (C120955my) obj;
        C24750yX.A0G(c120955my, 0);
        IO6 io6 = (IO6) c22477AmH.A01;
        InterfaceC22548AnS interfaceC22548AnS = io6.A0B;
        boolean z = io6.A0F;
        Function2 function2 = (Function2) c22477AmH.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(C0RG.A01)), C8t6.A00(C0RG.A0C), 0);
        C41681s6 c41681s6 = c120955my.A00;
        return AbstractC165607oQ.A0c(new C25116Bqj(io6.A00, io6.A01, interfaceC22548AnS, io6.A0D, null, null, function2, 2132019008, 1440, z), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0I);
    }

    public static Object A04(Object obj, C22477AmH c22477AmH) {
        BRQ brq;
        boolean z;
        C170877yM c170877yM = (C170877yM) obj;
        C24750yX.A0G(c170877yM, 0);
        C24748Bkn c24748Bkn = (C24748Bkn) c22477AmH.A01;
        C81433qH c81433qH = (C81433qH) c22477AmH.A00;
        Note note = c24748Bkn.A01;
        if (note != null && !(z = (brq = c24748Bkn.A02).A09) && c170877yM.A01() == TextTabSelectedEvent.A03) {
            EB0 eb0 = c24748Bkn.A04;
            if (eb0 != null) {
                eb0.CZP();
            }
            c81433qH.A0E(EnumC81693qi.A1U, brq.A01, C2KO.A05, brq.A02, C2KS.A06, brq.A05, brq.A00, note.A05, AbstractC22358AkJ.A0B(brq.A06), note.A02, z, brq.A08, false);
        }
        AbstractC167517se.A02(c24748Bkn.A06, c170877yM.A01());
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22477AmH c22477AmH) {
        C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
        C196399Ni c196399Ni = (C196399Ni) c22477AmH.A01;
        PlayerOrigin playerOrigin = c196399Ni.A03;
        C6J9 c6j9 = c196399Ni.A04;
        c4b5A0F.A00();
        C167227rv c167227rvA07 = ((C131276Fw) C272118f.A01(66885)).A07(playerOrigin, c6j9.A03());
        C6IC c6icA07 = c167227rvA07.A07();
        C167327sI c167327sI = (C167327sI) c167227rvA07.A03.get();
        if (c6icA07 != null) {
            c6icA07.A0A((c167327sI == null || !c167327sI.A1R()) ? new C6JU(EnumC105054wK.A2g, -1) : new C6IF(EnumC105054wK.A2g));
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22477AmH c22477AmH) {
        InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) c22477AmH.A01;
        Object objA00 = ((C80023nd) interfaceC44594KzE.getState()).A00(AbstractC191508zu.class);
        if (!(objA00 instanceof C1920693j) && !(objA00 instanceof C93T)) {
            C78333kU.A00.A03("PostCallMiddleware", AnonymousClass001.A0Z(objA00, "Ignoring PreCallState transition. Current PreCallState: ", AnonymousClass001.A0k()));
        } else if (((C80023nd) interfaceC44594KzE.getState()).A00 == null) {
            interfaceC44594KzE.AkA().invoke(new C4M8((AbstractC191508zu) ((C22571Anq) obj).A00));
        }
        return ((Function1) c22477AmH.A00).invoke(obj);
    }

    public static Object A07(Object obj, C22477AmH c22477AmH, int i) {
        Integer num;
        C62112rg c62112rgA0A;
        AbstractC09640Lv c23232AzQ;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC165617oR.A0b(obj).BqK((C6PD) c22477AmH.A00, (C6PD) c22477AmH.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A05(obj, c22477AmH);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                HandlerThreadC51365Orl handlerThreadC51365Orl = (HandlerThreadC51365Orl) obj;
                C24750yX.A0G(handlerThreadC51365Orl, 0);
                handlerThreadC51365Orl.A03(((RawVideoMixer) c22477AmH.A01).A00);
                ((InterfaceC09350Kg) c22477AmH.A00).resumeWith(handlerThreadC51365Orl);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A02(obj, c22477AmH);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                c49412Fr.A01 = true;
                c49412Fr.A02(C29991E4g.A00, AbstractC22352AkD.A1a());
                C25271BtR c25271BtR = (C25271BtR) c22477AmH.A01;
                C40832JUj c40832JUj = c25271BtR.A00;
                C2JG c2jg = (C2JG) c22477AmH.A00;
                c49412Fr.A02(new C36627Hac(0, c2jg, c25271BtR), new Object[]{c40832JUj, c2jg.A00()});
                return C0Es.A00;
            case 44:
                C89744Gn c89744Gn = ((C196409Nj) c22477AmH.A01).A05;
                if (c89744Gn != null) {
                    C170877yM c170877yM = new C170877yM();
                    c170877yM.A02(RequestCancelRecording.A03);
                    c89744Gn.A00(c170877yM);
                }
                return C0Es.A00;
            case 45:
                AbstractC22354AkF.A15(((C9LT) c22477AmH.A01).A01, AbstractC165617oR.A0F(obj));
                return C0Es.A00;
            case 46:
                return A03(obj, c22477AmH);
            case 47:
                C206459ql c206459ql = (C206459ql) c22477AmH.A00;
                num = ((C25052Bph) c22477AmH.A01).A02;
                C24750yX.A0G(num, 0);
                c62112rgA0A = C18O.A0A(C273418w.A03(c206459ql.A00), C18M.A00(1020));
                c23232AzQ = new C23236AzU();
                c23232AzQ.A07("ui_component", AbstractC22364AkP.A0c(c23232AzQ, num));
                AbstractC22364AkP.A0u(c23232AzQ, c62112rgA0A);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C206459ql c206459ql2 = (C206459ql) c22477AmH.A00;
                num = ((C24158BbH) c22477AmH.A01).A01;
                C24750yX.A0G(num, 0);
                c62112rgA0A = C18O.A0A(C273418w.A03(c206459ql2.A00), C18M.A00(1009));
                c23232AzQ = new C23232AzQ();
                c23232AzQ.A07("ui_component", AbstractC22364AkP.A0c(c23232AzQ, num));
                AbstractC22364AkP.A0u(c23232AzQ, c62112rgA0A);
                return C0Es.A00;
            default:
                C22609AoT c22609AoT = (C22609AoT) c22477AmH.A01;
                if (!c22609AoT.A00.A00()) {
                    Sticker sticker = c22609AoT.A01;
                    String str = sticker.A0D;
                    C24750yX.A0G(str, 0);
                    C7Z6 c7z6 = new C7Z6();
                    c7z6.A03 = str;
                    c7z6.A00 = sticker;
                    c7z6.A05 = c22609AoT.A03;
                    c7z6.A04 = AbstractC93744aC.A0j();
                    HotLikeSendEvent hotLikeSendEvent = new HotLikeSendEvent(c7z6);
                    C4H5 c4h5 = c22609AoT.A02;
                    c4h5.ARf(hotLikeSendEvent);
                    c4h5.ARf(new AvatarHotLikeSendEvent());
                }
                return C0Es.A00;
        }
    }

    public static Object A08(Object obj, C22477AmH c22477AmH, int i) throws IllegalStateException {
        MZH mzh;
        String strA0Z;
        Double dValueOf;
        TreeJNI treeJNI;
        switch (i) {
            case 34:
                ((NOJ) C272118f.A01(132741)).A04(AbstractC22353AkE.A09((C2H4) c22477AmH.A00));
                NKT.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                return C71T.A00((C71T) c22477AmH.A01, abstractC1519679d != null ? abstractC1519679d.A03 : null, ((GenerateText2StickerParams) c22477AmH.A00).A02);
            case 36:
                C2J8 c2j8 = (C2J8) AbstractC165617oR.A0o(c22477AmH.A00);
                C24750yX.A0G(c22477AmH.A01, 0);
                C2J8.A0M(c2j8, 51);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C38531IOy c38531IOy = (C38531IOy) c22477AmH.A01;
                mzh = c38531IOy.A01;
                strA0Z = AbstractC10760Rg.A0Z(c38531IOy.A02, "_component_tap");
                dValueOf = Double.valueOf(0.0d);
                treeJNI = (TreeJNI) c22477AmH.A00;
                long intValue = treeJNI == null ? -1L : treeJNI.getIntValue(-1577037612);
                mzh.A00(dValueOf, strA0Z, intValue);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C38532IOz c38532IOz = (C38532IOz) c22477AmH.A01;
                mzh = c38532IOz.A01;
                strA0Z = AbstractC10760Rg.A0Z(c38532IOz.A02, "_component_tap");
                dValueOf = Double.valueOf(0.0d);
                treeJNI = (TreeJNI) c22477AmH.A00;
                mzh.A00(dValueOf, strA0Z, intValue);
                return C0Es.A00;
            default:
                return A07(obj, c22477AmH, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    private final void A09() {
        CUL cul;
        Function1 function1;
        C185328nb c185328nb;
        String str;
        CallParticipant callParticipantA02;
        UserProfile userProfile;
        String str2;
        CallParticipant callParticipantA022;
        UserProfile userProfile2;
        C92C c92c = (C92C) this.A01;
        C22692Aps c22692Aps = c92c.A05;
        C185298nY c185298nY = (C185298nY) this.A00;
        byte[] bArr = c185298nY.A01;
        String str3 = c185298nY.A00;
        C80113nm c80113nm = ((AbstractC189488wF) c92c).A01;
        String str4 = c80113nm.A04;
        C24750yX.A0C(c92c.A02);
        Map map = c92c.A08;
        Map map2 = c92c.A07;
        EB3 eb3 = c92c.A06.A01;
        C207739tU c207739tU = (C207739tU) C273418w.A0D(c92c.A03);
        ?? A0Q = C24750yX.A0Q(0, c22692Aps, bArr);
        C24750yX.A0G(str3, 2);
        C18O.A1O(str4, 3, map);
        AbstractC22362AkN.A1U(map2, eb3, c207739tU);
        SeV seV = new SeV();
        seV.A00 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iIntValue = eb3.BkE(seV).intValue();
        if (iIntValue == 0) {
            C78333kU.A00.A03("LocalMediaShareMiddlewareProvider", AbstractC50862Ofx.A00(176));
            return;
        }
        if (iIntValue == A0Q) {
            int iAyU = eb3.AyU(seV);
            C23943BRu c23943BRu = new C23943BRu(iAyU, str3);
            Map map3 = c22692Aps.A00;
            if (map3.containsKey(c23943BRu)) {
                cul = (CUL) map3.get(c23943BRu);
                if (cul == null) {
                    throw AnonymousClass001.A0P("lmsMediaBuilderMap contains null entry with key - possible race condition");
                }
                int i = cul.A00;
                int i2 = cul.A02;
                if (i >= i2) {
                    throw AnonymousClass001.A0P("Cannot add more chunks to this media,  addedChunks >= totalChunkCt");
                }
                int iAee = eb3.Aee(seV);
                int iAzz = eb3.Azz();
                if (iAee >= i2) {
                    throw AnonymousClass001.A0P("Invalid chunk index.  chunkIndex metadata >= totalChunkCt");
                }
                SeV[] seVArr = cul.A03;
                if (seVArr[iAee] != null) {
                    throw AnonymousClass001.A0P("Duplicate chunk received.");
                }
                seVArr[iAee] = seV;
                cul.A01 += seV.A00.length - iAzz;
                cul.A00++;
            } else {
                eb3.AyU(seV);
                int iAee2 = eb3.Aee(seV);
                int iBKP = eb3.BKP(seV);
                if (iBKP < A0Q) {
                    throw AnonymousClass001.A0P("Total chunks metadata can not be <1.");
                }
                if (iAee2 >= iBKP) {
                    throw AnonymousClass001.A0P("Invalid chunk index.  chunkIndex metadata >= totalChunkCt");
                }
                SeV[] seVArr2 = new SeV[iBKP];
                int i3 = 0;
                do {
                    seVArr2[i3] = null;
                    i3++;
                } while (i3 < iBKP);
                seVArr2[iAee2] = seV;
                int length = seV.A00.length - eb3.Azz();
                cul = new CUL();
                cul.A02 = iBKP;
                cul.A03 = seVArr2;
                cul.A01 = length;
                cul.A00 = A0Q == true ? 1 : 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map3.put(c23943BRu, cul);
            }
            if (cul.A00 != cul.A02) {
                return;
            }
            try {
                byte[] bArr2 = new byte[cul.A01];
                int iAzz2 = eb3.Azz();
                int i4 = 0;
                for (SeV seV2 : cul.A03) {
                    if (seV2 == null) {
                        throw AnonymousClass001.A0P("Chunk is null, cannot build media.");
                    }
                    byte[] bArr3 = seV2.A00;
                    int length2 = bArr3.length - iAzz2;
                    System.arraycopy(bArr3, iAzz2, bArr2, i4, length2);
                    i4 += length2;
                }
                C78333kU c78333kU = C78333kU.A00;
                int length3 = bArr2.length;
                c78333kU.A05("ChunkedMediaBuilder", AbstractC10760Rg.A0V("reassembled chunked image. Total size: ", length3), null);
                Long lA0l = C18N.A0l(length3);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, length3);
                map3.remove(c23943BRu);
                C23943BRu c23943BRu2 = new C23943BRu(iAyU, str3);
                if (bitmapDecodeByteArray == null) {
                    return;
                }
                map2.put(c23943BRu2, bitmapDecodeByteArray);
                Function1 function12 = c80113nm.A00;
                C185328nb c185328nb2 = new C185328nb();
                c185328nb2.A01 = c23943BRu2;
                c185328nb2.A00 = bitmapDecodeByteArray;
                c185328nb2.A02 = lA0l;
                c185328nb = c185328nb2;
                function1 = function12;
            } catch (Exception e) {
                C78333kU.A00.A05("LmsMediaChunkProcessor", "exception parsing payload", e);
                return;
            }
        } else if (iIntValue == 2) {
            CallModel callModelA0i = AbstractC165637oT.A0i(c80113nm);
            if (callModelA0i == null || (callParticipantA02 = C8R2.A02(callModelA0i, str3)) == null || (userProfile = callParticipantA02.userProfile) == null || ((str = userProfile.name) == null && (str = userProfile.firstName) == null)) {
                str = "";
            }
            Function1 function13 = c80113nm.A00;
            int iB5P = eb3.B5P(seV);
            C185458np c185458np = new C185458np();
            c185458np.A00 = iB5P;
            c185458np.A01 = str;
            c185458np.A02 = str3;
            c185328nb = c185458np;
            function1 = function13;
        } else {
            if (iIntValue != 3) {
                int iAwa = eb3.Awa(seV);
                Future future = (Future) JJ3.A00.get(Integer.valueOf(iAwa));
                if (future != null) {
                    future.cancel(false);
                }
                c207739tU.A01.markerEnd(592451285, iAwa, (short) 2);
                return;
            }
            CallModel callModelA0i2 = AbstractC165637oT.A0i(c80113nm);
            if (callModelA0i2 == null || (callParticipantA022 = C8R2.A02(callModelA0i2, str3)) == null || (userProfile2 = callParticipantA022.userProfile) == null || ((str2 = userProfile2.name) == null && (str2 = userProfile2.firstName) == null)) {
                str2 = "";
            }
            Function1 function14 = c80113nm.A00;
            C200029d4 c200029d4 = new C200029d4();
            c200029d4.A00 = str2;
            c200029d4.A01 = str3;
            c185328nb = c200029d4;
            function1 = function14;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c185328nb);
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01f5  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalStateException {
        Function1 function1;
        Object obj2;
        B6B b6b;
        CallApi callApiAZD;
        Function0 function0;
        EB9 eb9;
        FbUserSession fbUserSession;
        LJV ljv;
        boolean z;
        C194739Gn c194739Gn;
        BOE boeA0w;
        Bundle bundle;
        CJC cjc;
        int i = this.f942$t;
        switch (i) {
            case 0:
                C27513CwU c27513CwU = (C27513CwU) obj;
                C24750yX.A0G(c27513CwU, 0);
                c27513CwU.A00();
                function1 = (Function1) ((BTP) this.A00).A00;
                obj2 = ((AbstractC27649CzK) this.A01).A03;
                function1.invoke(obj2);
                return C0Es.A00;
            case 1:
                bundle = (Bundle) this.A01;
                cjc = CJC.A03;
                bundle.putSerializable("notes_nux_result_action", cjc);
                ((Fragment) this.A00).getChildFragmentManager().A1P("notes_nux_result_key", bundle);
                return C0Es.A00;
            case 2:
                bundle = (Bundle) this.A01;
                cjc = CJC.A02;
                bundle.putSerializable("notes_nux_result_action", cjc);
                ((Fragment) this.A00).getChildFragmentManager().A1P("notes_nux_result_key", bundle);
                return C0Es.A00;
            case 3:
                Bundle bundle2 = (Bundle) this.A00;
                bundle2.putSerializable("notes_nux_result_action", CJC.A02);
                C09Z c09z = (C09Z) this.A01;
                AbstractC22354AkF.A14(bundle2, c09z, "notes_nux_result_key");
                c09z.A0z();
                return C0Es.A00;
            case 4:
                function1 = ((C24563Bho) this.A01).A03;
                obj2 = this.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 5:
                function1 = ((C24563Bho) this.A01).A04;
                obj2 = this.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 6:
                throw AnonymousClass001.A0R("note");
            case 7:
                C24565Bhq c24565Bhq = (C24565Bhq) this.A01;
                C24750yX.A0F(obj);
                if (!AbstractC203349kd.A00(AbstractC165617oR.A09(this.A00), c24565Bhq.A00, PfT.A02)) {
                    C27186CqH c27186CqH = c24565Bhq.A01;
                    if (c27186CqH != null) {
                        c27186CqH.A00 = c27186CqH.A01;
                        c27186CqH.A01 = null;
                    }
                    c24565Bhq.A04.invoke(obj);
                }
                return C0Es.A00;
            case 8:
                return A04(obj, this);
            case 9:
                Object objA0Q = ((C47P) this.A00).A0Q(C119115jC.class, obj);
                if (objA0Q == null) {
                    throw AnonymousClass001.A0L("Promotion deserialization resolved to null");
                }
                QuickPromotionDefinition quickPromotionDefinitionA03 = QuickPromotionDefinition.Companion.A03((C119115jC) objA0Q);
                if (quickPromotionDefinitionA03 != null) {
                    return new C119195jf(quickPromotionDefinitionA03);
                }
                throw AnonymousClass001.A0L("Invalid deserialized promotion");
            case 10:
                C24300BdZ c24300BdZ = (C24300BdZ) this.A01;
                EB9 eb92 = c24300BdZ.A02;
                C41717JmN c41717JmN = c24300BdZ.A01;
                if (c41717JmN != null) {
                    c41717JmN.A01("retry_loading", "retry_button");
                }
                eb92.CQp();
                return C0Es.A00;
            case 11:
                ((C2JG) this.A00).A05(C29930E1x.A00);
                throw AnonymousClass001.A0R("onClickEventHandler");
            case 12:
                C24900BnF c24900BnF = (C24900BnF) this.A01;
                C2H4 c2h4 = (C2H4) this.A00;
                fbUserSession = c24900BnF.A00;
                ljv = c24900BnF.A01;
                C27792D4l c27792D4lA02 = AbstractC22358AkJ.A0c().A02(CO6.A01, fbUserSession);
                c27792D4lA02.A01 = EnumC26023CNx.A08;
                c27792D4lA02.A00 = CO3.A01;
                c27792D4lA02.A01();
                AbstractC480329m.A00(c2h4);
                z = false;
                C273418w c273418wA0A = AbstractC22354AkF.A0A();
                c194739Gn = ((CRV) AbstractC29061Hl.A06(fbUserSession, 68169)).A00;
                if (c194739Gn == null) {
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = ljv.A00;
                    if (dialogInterfaceC37358Hog != null) {
                        dialogInterfaceC37358Hog.dismiss();
                    }
                    ljv.A00();
                } else {
                    C194669Gg c194669GgA0w = c194739Gn.A0w();
                    String strA0m = (c194669GgA0w == null || (boeA0w = c194669GgA0w.A0w()) == null) ? null : boeA0w.A0m();
                    if (c194739Gn.A0m() != null && strA0m != null) {
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, c194739Gn.A0m(), AbstractC44809L6o.A00(385));
                        C06T.A00(c06tA0Q, false, "store_preference");
                        C06T.A00(c06tA0Q, strA0m, "app_id");
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(z), "block_messaging");
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C23797BMc.class, "InstantGameCustomUpdateBlockMessagingMutation", null, "input", "fbandroid", -1612408949, 288, 4099645991L, 4099645991L, false, true));
                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                        AbstractC93734aB.A1N(c99824lLA02, 184570512895732L);
                        C273418w.A0J(c273418wA0A, new LFk(ljv, 42), c1obA02.A05(c99824lLA02, C1081055s.A01));
                        DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = ljv.A00;
                        if (dialogInterfaceC37358Hog2 != null) {
                            dialogInterfaceC37358Hog2.dismiss();
                        }
                    }
                }
                return C0Es.A00;
            case 13:
                C24900BnF c24900BnF2 = (C24900BnF) this.A01;
                C2H4 c2h42 = (C2H4) this.A00;
                fbUserSession = c24900BnF2.A00;
                ljv = c24900BnF2.A01;
                C27792D4l c27792D4lA022 = AbstractC22358AkJ.A0c().A02(CO6.A01, fbUserSession);
                c27792D4lA022.A01 = EnumC26023CNx.A08;
                c27792D4lA022.A00 = CO3.A0B;
                c27792D4lA022.A01();
                AbstractC480329m.A00(c2h42);
                z = true;
                C273418w c273418wA0A2 = AbstractC22354AkF.A0A();
                c194739Gn = ((CRV) AbstractC29061Hl.A06(fbUserSession, 68169)).A00;
                if (c194739Gn == null) {
                }
                return C0Es.A00;
            case 14:
                C25212BsP c25212BsP = (C25212BsP) this.A01;
                C2JG c2jg = (C2JG) this.A00;
                if (!AbstractC165627oS.A1Y(c2jg) && (eb9 = c25212BsP.A00) != null) {
                    c2jg.A05(E22.A00);
                    eb9.CRm(new DUX(c2jg));
                }
                return C0Es.A00;
            case 15:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R(AbstractC36434HSp.A00(413));
            case 16:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                c49412FrA0g.A03(C44049Kpl.A00, AbstractC22352AkD.A1a());
                c49412FrA0g.A01(this.A01, null, C29091Dn0.A00);
                c49412FrA0g.A01(this.A00, null, C29092Dn1.A00);
                return C0Es.A00;
            case 17:
                AG1 ag1 = new AG1();
                MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate = (MessengerMetaAiRsysDelegate) this.A01;
                return AbstractC203689lE.A00(messengerMetaAiRsysDelegate.A00, messengerMetaAiRsysDelegate.A05, new C25819CEh(messengerMetaAiRsysDelegate.A01), ag1, null, C273418w.A0E(messengerMetaAiRsysDelegate.A02), true, ((P10) this.A00).A0H);
            case 18:
                C24750yX.A0G(obj, 0);
                return ((InterfaceC44594KzE) this.A00).AkA().invoke(obj);
            case 19:
                C24750yX.A0G(obj, 0);
                Object obj3 = ((HTN) this.A01).A01;
                InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) this.A00;
                synchronized (obj3) {
                    interfaceC44594KzE.B9u().invoke(obj);
                }
                return C0Es.A00;
            case 20:
                C24750yX.A0G(obj, 0);
                Object obj4 = ((HTN) this.A01).A01;
                InterfaceC44594KzE interfaceC44594KzE2 = (InterfaceC44594KzE) this.A00;
                synchronized (obj4) {
                    function0 = (Function0) interfaceC44594KzE2.BGd().invoke(obj);
                }
                return function0;
            case 21:
                C24750yX.A0G(obj, 0);
                AbstractC189488wF abstractC189488wF = (AbstractC189488wF) this.A00;
                boolean zA04 = abstractC189488wF.A04();
                Function1 function12 = (Function1) this.A01;
                return zA04 ? abstractC189488wF.A03(obj, function12) : function12.invoke(obj);
            case 22:
                return new C22563Ani(((Number) obj).intValue(), 21, this.A01, this.A00);
            case 23:
                A09();
                return C0Es.A00;
            case 24:
                C36556HYj c36556HYj = ((C92C) this.A01).A06;
                ((Handler) c36556HYj.A0E.getValue()).post(new RunnableC28774DgZ(c36556HYj, ((C185308nZ) this.A00).A00));
                return C0Es.A00;
            case 25:
                C24750yX.A0G(obj, 0);
                if (obj instanceof C185208nP) {
                    C78333kU.A00.A04("PostCallMiddleware", "PostCallCompleteAction received. Ensuring call transition to idle.", null);
                    InterfaceC44594KzE interfaceC44594KzE3 = (InterfaceC44594KzE) this.A01;
                    C24750yX.A0K(interfaceC44594KzE3, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpStore");
                    InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(((C80113nm) interfaceC44594KzE3).A04);
                    if (interfaceC186928qq != null && (callApiAZD = interfaceC186928qq.AZD()) != null) {
                        callApiAZD.removeWhenEnded();
                    }
                } else if (obj instanceof C185218nQ) {
                    InterfaceC44594KzE interfaceC44594KzE4 = (InterfaceC44594KzE) this.A01;
                    State state = (State) ((C80023nd) interfaceC44594KzE4.getState()).A00(State.class);
                    if (state != null && state.callState == 4) {
                        interfaceC44594KzE4.AkA().invoke(C185208nP.A00);
                    }
                    Object objA00 = ((C80023nd) interfaceC44594KzE4.getState()).A00(AbstractC191508zu.class);
                    if (C24750yX.areEqual(objA00, C1920693j.A00) || C24750yX.areEqual(objA00, C93T.A00)) {
                        interfaceC44594KzE4.AkA().invoke(new C22571Anq(new C8BR(1, objA00 instanceof C1920693j ? AbstractC165597oP.A00(298) : ""), 22));
                    }
                    C191268zP.A00(null, null, interfaceC44594KzE4, 6);
                } else {
                    if (C22571Anq.A00(22, obj)) {
                        return A06(obj, this);
                    }
                    if (obj instanceof C185228nR) {
                        InterfaceC44594KzE interfaceC44594KzE5 = (InterfaceC44594KzE) this.A01;
                        if (!C8CO.A01((C80023nd) interfaceC44594KzE5.getState()).A01) {
                            interfaceC44594KzE5.AkA().invoke(C185208nP.A00);
                        }
                    } else if (obj instanceof C185238nS) {
                        C191268zP.A00(null, 0, (InterfaceC44594KzE) this.A01, 12);
                    } else if (C4M8.A00(1, obj)) {
                        C191268zP.A00((AbstractC191508zu) ((C4M8) obj).A00, null, (InterfaceC44594KzE) this.A01, 10);
                    }
                }
                return ((Function1) this.A00).invoke(obj);
            case 26:
                C78343kV.A03.A05(AbstractC165597oP.A00(357), "Not now button clicked \u2013 bypassing soft block and starting call", C18N.A1Z());
                D8S d8s = (D8S) AbstractC165617oR.A0o(this.A00);
                InterfaceC30133E9t interfaceC30133E9t = d8s.A00;
                if (interfaceC30133E9t != null) {
                    interfaceC30133E9t.ByH();
                }
                d8s.A00 = null;
                AbstractC22359AkK.A1C((Fragment) this.A01);
                return C0Es.A00;
            case 27:
                return A00(obj, this);
            case 28:
                C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
                AbstractC22352AkD.A1V(this.A00, c189608wUA0T);
                C189358w1 c189358w1 = new C189358w1(this.A01, 12);
                if (c189608wUA0T.A00 != null) {
                    throw AbstractC165607oQ.A10();
                }
                c189608wUA0T.A00 = c189358w1;
                return C0Es.A00;
            case 29:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                MultiCallCallLifecycle multiCallCallLifecycle = (MultiCallCallLifecycle) this.A01;
                C80113nm c80113nm = (C80113nm) this.A00;
                activity = null;
                FragmentActivity activity = null;
                if (zBooleanValue) {
                    AbstractC191518zv abstractC191518zvA00 = AbstractC185198nO.A00(c80113nm);
                    boolean z2 = abstractC191518zvA00 instanceof C184798mc;
                    C78353kW c78353kW = C78343kV.A03;
                    if (z2) {
                        c78353kW.A05("MultiCallCallLifecycle", "Answering multi-call", new Object[0]);
                        FbUserSession fbUserSession2 = multiCallCallLifecycle.A01;
                        C4Z1 c4z1 = ((C176878Pi) AbstractC29061Hl.A06(fbUserSession2, 68446)).A00;
                        if (c4z1 != null && (b6b = ((InCallActivity) c4z1).A07) != null) {
                            activity = b6b.getActivity();
                        }
                        ((C1929998q) AbstractC272018e.A05(68444)).A01(activity, fbUserSession2, AnonymousClass993.A0A, ((C184798mc) abstractC191518zvA00).A00);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Unexpected MultiCallState value: ");
                        sb.append(abstractC191518zvA00);
                        c78353kW.A05("MultiCallCallLifecycle", sb.toString(), new Object[0]);
                    }
                } else {
                    EnumC78313kS enumC78313kS = EnumC78313kS.A1D;
                    String str = c80113nm.A04;
                    CallModel callModelA0i = AbstractC165637oT.A0i(c80113nm);
                    AbstractC78323kT.A00(enumC78313kS, null, str, callModelA0i != null ? callModelA0i.sharedCallId : null, C18O.A0x("reason", AbstractC165597oP.A00(302)));
                }
                return C0Es.A00;
            case 30:
                function1 = ((C24566Bhr) this.A01).A03;
                obj2 = ((BTE) this.A00).A02;
                function1.invoke(obj2);
                return C0Es.A00;
            case 31:
                return AbstractC22355AkG.A0v(obj, 0);
            case 32:
                return A01(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C27053Co4 c27053Co4 = ((C38465IMk) this.A01).A02;
                Context contextA09 = AbstractC22353AkE.A09((C2H4) this.A00);
                NOJ noj = (NOJ) C272118f.A01(132741);
                C24750yX.A0G(c27053Co4.A00, 0);
                NOJ.A03(noj);
                noj.A09 = false;
                NOJ.A02(contextA09, noj);
                File file = noj.A05;
                if (file != null) {
                    file.delete();
                }
                noj.A05 = null;
                Mv6 mv6 = noj.A04;
                if (mv6 != null) {
                    NKT.A01();
                    mv6.A02.A00();
                }
                NKT.A01();
                return C0Es.A00;
            default:
                return A08(obj, this, i);
        }
    }
}
