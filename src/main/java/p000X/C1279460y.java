package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.mentions.model.TextMentionRange;
import com.facebook.xapp.messaging.publicchats.join.jointointeract.ChannelJoinToInteractBottomSheetFragment;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineStart;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.PSIQueryPlan;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.60y */
/* loaded from: classes4.dex */
public final class C1279460y implements InterfaceC164377m3 {
    public final FbUserSession A00;
    public final MailboxThreadSourceKey A01;
    public final Context A02;

    public C1279460y(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A00 = fbUserSession;
        this.A02 = context;
        this.A01 = mailboxThreadSourceKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0745  */
    /* JADX WARN: Type inference failed for: r2v36, types: [X.6AB] */
    @Override // p000X.InterfaceC164377m3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HOV AXh(final ThreadKey threadKey) {
        Iterable iterableA1H;
        C67T[] c67tArr;
        boolean zA1J;
        boolean zA13;
        boolean zA0q;
        boolean z;
        Collection collectionA1F;
        C68G c68g;
        C68G c68g2;
        C21415ALv c21415ALv;
        final List listA0C;
        C68G c68g3;
        C24750yX.A0G(threadKey, 0);
        C67H c67h = (C67H) C273318u.A05(this.A02, 66675);
        final FbUserSession fbUserSession = this.A00;
        C67P c67p = new C67P(fbUserSession, threadKey);
        InterfaceC76673fl interfaceC76673fl = c67h.A01.A00.A00;
        C273318u.A06(interfaceC76673fl, 69023);
        final Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        boolean zA15 = threadKey.A15();
        if (zA15) {
            C67T c67t = new C67T(fbUserSession) { // from class: X.67U
                public final FbUserSession A00;
                public final C273418w A02 = C273518x.A00(65574);
                public final C273418w A01 = C273518x.A00(67656);

                {
                    this.A00 = fbUserSession;
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
                @Override // p000X.C67T
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    boolean z2;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    if (interfaceC165077nI.BON(i) != null) {
                        z2 = C18N.A1V(C1DO.A0A, C1CO.A08(), 36323023753924328L);
                    }
                    if (!z2 || !AbstractC93754aD.A1Y(this.A01)) {
                        return null;
                    }
                    C131206Fh c131206Fh = new C131206Fh();
                    c131206Fh.A00 = AbstractC93744aC.A0k(AbstractC93744aC.A06(this.A02), 2132025822);
                    return c131206Fh;
                }
            };
            C67T c67t2 = new C67T(fbUserSession) { // from class: X.67V
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p000X.C67T
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    C24750yX.A0G(c186328po, 0);
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C24750yX.A0G(interfaceC21890AcA, 3);
                    C24750yX.A0G(capabilities, 6);
                    C24750yX.A0G(c6d4, 7);
                    if (C6DK.A02(interfaceC165077nI, i)) {
                        FbUserSession fbUserSession2 = this.A00;
                        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343209363384022L);
                        String str = ((FbUserSessionImpl) fbUserSession2).A02;
                        if (zAc4 && c6dj != 0) {
                            ECS ecs = (ECS) c6dj;
                            int count = ecs.mResultSet.getCount();
                            for (int i3 = 0; i3 < count; i3++) {
                                C9HM c9hm = new C9HM(str, ecs.mResultSet.getLong(i3, 168));
                                C189428w8 c189428w8 = C189428w8.A00;
                                if (!c189428w8.A02(c9hm)) {
                                    boolean zAreEqual = C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i3, 235), true);
                                    String string = ecs.mResultSet.getString(i3, 1);
                                    Long lA0g = string != null ? AbstractC18180ln.A0g(string) : null;
                                    String string2 = ecs.mResultSet.getString(i3, 225);
                                    int iAZp = c6dj.AZp(i3);
                                    String string3 = ecs.mResultSet.getString(i3, 226);
                                    Long nullableLong = ecs.mResultSet.getNullableLong(i3, 234);
                                    String string4 = ecs.mResultSet.getString(i3, 227);
                                    String string5 = ecs.mResultSet.getString(i3, 229);
                                    C51763P0z c51763P0zA00 = AbstractC53009Pxm.A00(ecs.mResultSet.getNullableInteger(i3, 37), lA0g, nullableLong, ecs.mResultSet.getNullableLong(i3, 230), ecs.mResultSet.getNullableLong(i3, 232), string2, string3, string4, string5, ecs.mResultSet.getString(i3, 231), ecs.mResultSet.getString(i3, 233), ecs.mResultSet.getString(i3, 236), iAZp, zAreEqual, C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i3, 228), true));
                                    if (c51763P0zA00 != null) {
                                        c189428w8.A01(c9hm, c51763P0zA00);
                                    }
                                }
                            }
                        }
                    }
                    return null;
                }
            };
            C67W c67w = C67W.A01;
            C67X c67x = new C67X(false);
            C67Y c67y = C67Y.A00;
            C67Z c67z = C67Z.A00;
            C67T c67t3 = new C67T(fbUserSession) { // from class: X.67a
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
                @Override // p000X.C67T
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    String string;
                    WaveformData waveformDataA00;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    if (C6DK.A02(interfaceC165077nI, i) && c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 5 && (string = ecs.mResultSet.getString(0, 169)) != null) {
                            Uri uriA01 = ((C123075qq) C272118f.A01(68528)).A01(C0RG.A0C, string, null, ecs.mResultSet.getLong(0, 168));
                            C130836Dn c130836Dn = new C130836Dn();
                            c130836Dn.A01 = uriA01;
                            Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                            c130836Dn.A00 = nullableLong != null ? nullableLong.longValue() : -1L;
                            String string2 = ecs.mResultSet.getString(0, 188);
                            if (string2 != null) {
                                C272118f.A01(68502);
                                waveformDataA00 = C18N.A1X(C1CO.A03(), 72343488536061927L) ? AbstractC156417Vb.A00(string2) : null;
                            }
                            c130836Dn.A02 = waveformDataA00;
                            c130836Dn.A03 = ecs.mResultSet.getBoolean(0, 223);
                            return c130836Dn;
                        }
                    }
                    return null;
                }
            };
            C1292467b c1292467b = C1292467b.A00;
            C273318u.A06(interfaceC76673fl, 68743);
            final C1292667d c1292667d = new C1292667d(fbUserSession);
            C67T c67t4 = new C67T(fbUserSession, c1292667d) { // from class: X.67e
                public final FbUserSession A00;
                public final C1292667d A01;

                {
                    this.A00 = fbUserSession;
                    this.A01 = c1292667d;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p000X.C67T
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    C24750yX.A0G(c6d4, 7);
                    if (c6dj != 0 && ((ECS) c6dj).mResultSet.getCount() != 0) {
                        int iAZp = c6dj.AZp(0);
                        Integer numBPX = c6dj.BPX();
                        if (iAZp == 7 && numBPX != null && numBPX.intValue() == 2016) {
                            C6FQ c6fqA00 = C6DR.A00.A00(this.A00, this.A01, c6dj);
                            if (c6fqA00 != null) {
                                return c6fqA00;
                            }
                            C18960nH.A0F("TamQuicksnapReplySourceMailboxAdapter", "TamXmaMessageBuilderFactory returned null for quicksnap");
                        }
                    }
                    return null;
                }
            };
            C1292867f c1292867f = C1292867f.A00;
            C273318u.A06(interfaceC76673fl, 68743);
            final C1292667d c1292667d2 = new C1292667d(fbUserSession);
            C67T c67t5 = new C67T(fbUserSession, c1292667d2) { // from class: X.67g
                public final FbUserSession A00;
                public final C1292667d A01;

                {
                    this.A00 = fbUserSession;
                    this.A01 = c1292667d2;
                }

                @Override // p000X.C67T
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    Integer numBPX;
                    int iIntValue;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C24750yX.A0G(c6d4, 7);
                    if (!C6DK.A02(interfaceC165077nI, i)) {
                        return null;
                    }
                    FbUserSession fbUserSession2 = this.A00;
                    if (c6dj != null && (numBPX = c6dj.BPX()) != null && ((iIntValue = numBPX.intValue()) == 2000 || iIntValue == 3006)) {
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        if (c6d4.A0V) {
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                            if (mobileConfigUnsafeContext.Ac4(36321082428507396L) && mobileConfigUnsafeContext.Ac4(36321082428966153L)) {
                                return null;
                            }
                        }
                    }
                    return C6DR.A00.A00(fbUserSession2, this.A01, c6dj);
                }
            };
            C1293067h c1293067h = C1293067h.A00;
            C1293167i c1293167i = C1293167i.A01;
            C1293267j c1293267j = C1293267j.A00;
            C1293367k c1293367k = C1293367k.A00;
            final InterfaceC163117jv interfaceC163117jv = c67h.A0K;
            InterfaceC163167k0[] interfaceC163167k0ArrA03 = C67H.A03(fbUserSession, threadKey, c67h);
            final InterfaceC163167k0[] interfaceC163167k0Arr = (InterfaceC163167k0[]) Arrays.copyOf(interfaceC163167k0ArrA03, interfaceC163167k0ArrA03.length);
            C67T c67t6 = new C67T(fbUserSession, interfaceC163117jv, interfaceC163167k0Arr) { // from class: X.682
                public final FbUserSession A00;
                public final InterfaceC163117jv A01;
                public final List A02;

                {
                    C24750yX.A0G(interfaceC163117jv, 2);
                    C24750yX.A0G(interfaceC163167k0Arr, 3);
                    this.A00 = fbUserSession;
                    this.A01 = interfaceC163117jv;
                    this.A02 = AbstractC16250gj.A1H(Arrays.copyOf(interfaceC163167k0Arr, interfaceC163167k0Arr.length));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p000X.C67T
                public AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    C6DJ c6dj2;
                    C24750yX.A0G(c186328po, 0);
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C24750yX.A0G(c6d4, 7);
                    Integer numBAD = interfaceC165077nI.BAD(i);
                    if (numBAD != null && numBAD.intValue() == 1 && (c6dj2 = (C6DJ) this.A01.AWM(interfaceC165077nI, i)) != 0 && C18N.A04((ECS) c6dj2) > 0) {
                        Iterator it = this.A02.iterator();
                        while (it.hasNext()) {
                            AbstractC187598s8 abstractC187598s8A4n = ((InterfaceC163167k0) it.next()).A4n(c186328po, c6dj2, interfaceC165077nI, c6d4, i);
                            if (abstractC187598s8A4n != null) {
                                return abstractC187598s8A4n;
                            }
                        }
                    }
                    return null;
                }
            };
            AnonymousClass683 anonymousClass683 = AnonymousClass683.A00;
            C0M4 c0m4 = c67h.A04.A00;
            c0m4.get();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            C1DO c1do = C1DO.A07;
            final boolean zAcD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36315726624008297L);
            c0m4.get();
            final boolean zAcD2 = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 2342158735839537275L);
            c67tArr = new C67T[]{c67t, c67t2, c67w, c67x, c67y, c67z, c67t3, c1292467b, c67t4, c1292867f, c67t5, c1293067h, c1293167i, c1293267j, c1293367k, c67t6, anonymousClass683, new C67T(fbUserSession, threadKey, zAcD, zAcD2) { // from class: X.684
                public final FbUserSession A00;
                public final C273418w A01 = C273518x.A00(65663);
                public final ThreadKey A02;
                public final boolean A03;
                public final boolean A04;

                {
                    this.A00 = fbUserSession;
                    this.A02 = threadKey;
                    this.A03 = zAcD;
                    this.A04 = zAcD2;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
                /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
                @Override // p000X.C67T
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    Long lValueOf;
                    C28051Cd c28051Cd;
                    ImmutableList immutableListA00;
                    C89174Dt c89174Dt;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C24750yX.A0G(c6d4, 7);
                    if (interfaceC165077nI.AzB(i) != 55) {
                        return null;
                    }
                    if (this.A03 || this.A04) {
                        ThreadMetadata threadMetadata = c6d4.A02;
                        Long lValueOf2 = null;
                        if (threadMetadata == null || (immutableListA00 = threadMetadata.A00()) == null || (c89174Dt = (C89174Dt) AbstractC12100Xa.A0V(immutableListA00)) == null) {
                            lValueOf = null;
                            long jA0x = this.A02.A0x();
                            C28051Cd c28051Cd2 = C1DM.A4D;
                            C4JC c4jcA06 = C1DM.A46.A06(Uri.encode(String.valueOf(jA0x))).A06("/encypted_backup_first_client_encrypted_message_timestamp");
                            C24750yX.A0C(c4jcA06);
                            c28051Cd = (C28051Cd) c4jcA06;
                            if (c28051Cd != null) {
                                long jAxM = ((FbSharedPreferences) this.A01.A00.get()).AxM(c28051Cd, 0L);
                                if (jAxM != 0) {
                                    lValueOf2 = Long.valueOf(jAxM);
                                }
                            }
                            if (lValueOf == null) {
                                return null;
                            }
                            if (lValueOf2 != null && lValueOf.longValue() >= lValueOf2.longValue()) {
                                return null;
                            }
                        } else {
                            TreeWithGraphQL treeWithGraphQLA01 = c89174Dt.A00.A01(1917817772);
                            C24750yX.A0G(treeWithGraphQLA01, 1);
                            long jA0F = treeWithGraphQLA01.A0F();
                            int iA00 = treeWithGraphQLA01.A00(-765567173);
                            if (iA00 == 1) {
                                lValueOf = Long.valueOf(jA0F);
                                long jA0x2 = this.A02.A0x();
                                C28051Cd c28051Cd22 = C1DM.A4D;
                                C4JC c4jcA062 = C1DM.A46.A06(Uri.encode(String.valueOf(jA0x2))).A06("/encypted_backup_first_client_encrypted_message_timestamp");
                                C24750yX.A0C(c4jcA062);
                                c28051Cd = (C28051Cd) c4jcA062;
                                if (c28051Cd != null) {
                                }
                                if (lValueOf == null) {
                                }
                            } else {
                                AbstractC152307An.A00(iA00);
                                lValueOf = null;
                                long jA0x22 = this.A02.A0x();
                                C28051Cd c28051Cd222 = C1DM.A4D;
                                C4JC c4jcA0622 = C1DM.A46.A06(Uri.encode(String.valueOf(jA0x22))).A06("/encypted_backup_first_client_encrypted_message_timestamp");
                                C24750yX.A0C(c4jcA0622);
                                c28051Cd = (C28051Cd) c4jcA0622;
                                if (c28051Cd != null) {
                                }
                                if (lValueOf == null) {
                                }
                            }
                        }
                    }
                    return new C9Ws();
                }
            }};
        } else {
            if (!threadKey.A1S()) {
                if (threadKey.A16()) {
                    C133816Qg c133816Qg = C133816Qg.A00;
                    C133826Qh c133826Qh = C133826Qh.A00;
                    C133836Qi c133836Qi = C133836Qi.A00;
                    C67T c67t7 = new C67T(fbUserSession) { // from class: X.6Qj
                        public final FbUserSession A00;

                        {
                            this.A00 = fbUserSession;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
                        @Override // p000X.C67T
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                            Uri uriA03;
                            WaveformData waveformDataA00;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            if (C6DK.A02(interfaceC165077nI, i) && c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 5 && (uriA03 = AbstractC93754aD.A0f().A03(c6dj, 0)) != null) {
                                    C130836Dn c130836Dn = new C130836Dn();
                                    c130836Dn.A01 = uriA03;
                                    c130836Dn.A00 = AbstractC93754aD.A09(ecs.mResultSet.getNullableLong(0, 22));
                                    String string = ecs.mResultSet.getString(0, 188);
                                    if (string != null) {
                                        C272118f.A01(68502);
                                        waveformDataA00 = C18N.A1X(C1CO.A03(), 72343170708416140L) ? AbstractC156417Vb.A00(string) : null;
                                    }
                                    c130836Dn.A02 = waveformDataA00;
                                    c130836Dn.A03 = ecs.mResultSet.getBoolean(0, 223);
                                    return c130836Dn;
                                }
                            }
                            return null;
                        }
                    };
                    C133856Qk c133856Qk = C133856Qk.A00;
                    final Context context2 = c67h.A00;
                    iterableA1H = AbstractC16250gj.A1H(c133816Qg, c133826Qh, c133836Qi, c67t7, c133856Qk, new C67T(fbUserSession, context2) { // from class: X.6Qm
                        public final C273418w A00 = C273518x.A00(65574);
                        public final C273418w A01;
                        public final FbUserSession A02;

                        {
                            this.A02 = fbUserSession;
                            this.A01 = C273318u.A01(context2, 67097);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
                        @Override // p000X.C67T
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                            String strA0l;
                            String string;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            if (!interfaceC165077nI.BcD(i)) {
                                return null;
                            }
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (C18N.A04(ecs) <= 0 || c6dj.AZp(0) != 7 || (string = ecs.mResultSet.getString(0, 79)) == null || string.length() == 0) {
                                    long jBCz = interfaceC165077nI.BCz(i);
                                    C273418w.A0G(this.A01);
                                    int iA01 = C6D5.A01(interfaceC21890AcA, String.valueOf(jBCz));
                                    strA0l = (iA01 == -1 || !((ECS) interfaceC21890AcA).mResultSet.getBoolean(iA01, 27)) ? AbstractC93744aC.A0l(AbstractC93744aC.A06(this.A00), interfaceC165077nI.getName(i), 2132022517) : AbstractC93744aC.A06(this.A00).getString(2132022518);
                                    C24750yX.A0F(strA0l);
                                } else {
                                    strA0l = AbstractC93734aB.A16(ecs, 0, 79);
                                    if (strA0l == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                }
                            }
                            C131206Fh c131206Fh = new C131206Fh();
                            C24750yX.A0G(strA0l, 0);
                            c131206Fh.A00 = strA0l;
                            return c131206Fh;
                        }
                    }, C133896Qo.A01, C133906Qp.A01, C21409ALp.A00);
                } else if (threadKey.A1D()) {
                    c67tArr = new C67T[]{new C67X(false), C67Y.A00, C67Z.A00, C1293167i.A01, new C67T(fbUserSession) { // from class: X.67a
                        public final FbUserSession A00;

                        {
                            this.A00 = fbUserSession;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
                        @Override // p000X.C67T
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                            String string;
                            WaveformData waveformDataA00;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            if (C6DK.A02(interfaceC165077nI, i) && c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 5 && (string = ecs.mResultSet.getString(0, 169)) != null) {
                                    Uri uriA01 = ((C123075qq) C272118f.A01(68528)).A01(C0RG.A0C, string, null, ecs.mResultSet.getLong(0, 168));
                                    C130836Dn c130836Dn = new C130836Dn();
                                    c130836Dn.A01 = uriA01;
                                    Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                                    c130836Dn.A00 = nullableLong != null ? nullableLong.longValue() : -1L;
                                    String string2 = ecs.mResultSet.getString(0, 188);
                                    if (string2 != null) {
                                        C272118f.A01(68502);
                                        waveformDataA00 = C18N.A1X(C1CO.A03(), 72343488536061927L) ? AbstractC156417Vb.A00(string2) : null;
                                    }
                                    c130836Dn.A02 = waveformDataA00;
                                    c130836Dn.A03 = ecs.mResultSet.getBoolean(0, 223);
                                    return c130836Dn;
                                }
                            }
                            return null;
                        }
                    }, C1293067h.A00, C1292867f.A00, AnonymousClass683.A00, C1292467b.A00};
                } else {
                    iterableA1H = C17700kr.A00;
                }
                final Context context3 = c67h.A00;
                List listA0C2 = AbstractC061004r.A0C(new C67T[]{new C67T(fbUserSession, context3) { // from class: X.685
                    public final Context A00;
                    public final FbUserSession A01;
                    public final C273418w A03 = C273518x.A00(65574);
                    public final C273418w A02 = C273318u.A00(66182);

                    {
                        this.A00 = context3;
                        this.A01 = fbUserSession;
                    }

                    @Override // p000X.C67T
                    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                        C8Y9 c8y9AYC;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(capabilities, 6);
                        C24750yX.A0G(c6d4, 7);
                        if (!interfaceC165077nI.BV5(i) || !interfaceC165077nI.BWJ(i)) {
                            return null;
                        }
                        int iAzB = interfaceC165077nI.AzB(i);
                        String strAzS = interfaceC165077nI.AzS(i);
                        Integer numAYE = interfaceC165077nI.AYE(i);
                        Long lA0b = numAYE != null ? C18O.A0b(numAYE) : null;
                        String strAYG = interfaceC165077nI.AYG(i);
                        String strAYH = interfaceC165077nI.AYH(i);
                        String str = C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta") ? "fb-biz-internal://admin_assignment" : null;
                        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                        Long lAYF = interfaceC165077nI.AYF(i);
                        if (lAYF == null) {
                            lAYF = null;
                            if (interfaceC113135SiB8u != null && (c8y9AYC = interfaceC113135SiB8u.AYC()) != null) {
                                lAYF = AbstractC93744aC.A0Z("target_id", c8y9AYC.A00);
                            }
                        }
                        C6FR c6fr = new C6FR();
                        String strAYJ = interfaceC165077nI.AYJ(i);
                        c6fr.A02 = C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta") ? (strAYJ == null || strAYJ.length() == 0) ? AbstractC93744aC.A06(this.A03).getString(2132019561) : AbstractC93744aC.A0l(AbstractC93744aC.A06(this.A03), strAYJ, 2132019560) : null;
                        c6fr.A01 = C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta") ? EnumC130866Dq.A08 : EnumC130866Dq.A03;
                        c6fr.A03 = null;
                        c6fr.A04 = false;
                        C6FT c6ft = (C6FT) C273418w.A0D(this.A02);
                        Context context4 = this.A00;
                        FbUserSession fbUserSession2 = this.A01;
                        C24750yX.A0F(strAzS);
                        if (C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta")) {
                            strAYG = AbstractC93744aC.A06(this.A03).getString(2132019559);
                        }
                        c6fr.A00 = c6ft.A01(context4, fbUserSession2, capabilities, lA0b, lAYF, strAzS, strAYG, strAYH, str, iAzB);
                        return c6fr;
                    }
                }, new C67T(context3, fbUserSession, threadKey) { // from class: X.686
                    public static final String[] A05 = {"https://www.instagram.com/", "https://www.facebook.com/", "https://fb.me/", "fb://", "fb-biz-internal://"};
                    public final Context A00;
                    public final FbUserSession A01;
                    public final ThreadKey A04;
                    public final C273418w A03 = C273518x.A00(65574);
                    public final C273418w A02 = C273318u.A00(66182);

                    {
                        this.A00 = context3;
                        this.A01 = fbUserSession;
                        this.A04 = threadKey;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
                    @Override // p000X.C67T
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                        String strBIV;
                        EnumC130866Dq enumC130866Dq;
                        C8Y9 c8y9AYC;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(capabilities, 6);
                        C24750yX.A0G(c6d4, 7);
                        if (!interfaceC165077nI.BV5(i) || interfaceC165077nI.BWJ(i) || (strBIV = interfaceC165077nI.BIV(i)) == null || strBIV.length() <= 0) {
                            return null;
                        }
                        Integer numAYD = interfaceC165077nI.AYD(i);
                        int iAzB = interfaceC165077nI.AzB(i);
                        String strAzS = interfaceC165077nI.AzS(i);
                        Integer numAYE = interfaceC165077nI.AYE(i);
                        Long lA0b = numAYE != null ? C18O.A0b(numAYE) : null;
                        String strAYG = interfaceC165077nI.AYG(i);
                        String strAYH = interfaceC165077nI.AYH(i);
                        String strAXK = interfaceC165077nI.AXK(i);
                        Long lA0Z = null;
                        if (strAXK != null && strAXK.length() != 0) {
                            String[] strArr = A05;
                            int i3 = 0;
                            while (!C24750yX.A0W(strArr[i3], 1, strAXK)) {
                                i3++;
                                if (i3 >= 5) {
                                    strAXK = null;
                                    break;
                                }
                            }
                        } else {
                            strAXK = null;
                            break;
                        }
                        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                        Long lAYF = interfaceC165077nI.AYF(i);
                        if (lAYF == null) {
                            if (interfaceC113135SiB8u != null && (c8y9AYC = interfaceC113135SiB8u.AYC()) != null) {
                                lA0Z = AbstractC93744aC.A0Z("target_id", c8y9AYC.A00);
                            }
                            lAYF = lA0Z;
                        }
                        FbUserSession fbUserSession2 = this.A01;
                        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159629171436822L);
                        String str = strAYH == null ? "" : strAYH;
                        ThreadKey threadKey2 = this.A04;
                        if (str.equals("admin_msg_view_genai_task")) {
                            ((C27834D8r) C272118f.A01(69309)).A02(EnumC26017CNr.ADMIN_TEXT, EnumC26019CNt.ADMIN_MESSAGE, threadKey2, lAYF, lA0b, AbstractC93754aD.A0s(lA0b));
                        }
                        C6FR c6fr = new C6FR();
                        if (iAzB == 2 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325484770712102L) && (strBIV = ((Resources) this.A03.A00.get()).getString(2132022287)) == null) {
                            C24750yX.A0F(strBIV);
                        }
                        c6fr.A02 = strBIV;
                        if (C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_lead") || C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_order")) {
                            enumC130866Dq = EnumC130866Dq.A0B;
                        } else if (C24750yX.areEqual(strAYH, "admin_msg_faq_fuzzy_match")) {
                            enumC130866Dq = EnumC130866Dq.A05;
                        } else if (C24750yX.areEqual(strAYH, "admin_add_knowledge")) {
                            enumC130866Dq = EnumC130866Dq.A07;
                        } else if (C24750yX.areEqual(strAYH, "admin_msg_change_thread_limit_sharing_permission")) {
                            enumC130866Dq = EnumC130866Dq.A0K;
                        } else if (numAYD != null && numAYD.intValue() == 15) {
                            enumC130866Dq = EnumC130866Dq.A04;
                        } else if (iAzB == 2) {
                            enumC130866Dq = EnumC130866Dq.A0D;
                        } else if (iAzB == 13) {
                            enumC130866Dq = EnumC130866Dq.A0A;
                        } else if (iAzB == 34) {
                            enumC130866Dq = EnumC130866Dq.A0J;
                        } else if (iAzB == 46) {
                            enumC130866Dq = EnumC130866Dq.A0O;
                        } else if (iAzB == 51) {
                            enumC130866Dq = EnumC130866Dq.A0I;
                        } else if (iAzB == 54) {
                            enumC130866Dq = EnumC130866Dq.A0P;
                        } else if (iAzB != 57) {
                            if (iAzB == 26) {
                                enumC130866Dq = EnumC130866Dq.A0G;
                            } else if (iAzB == 27 || iAzB == 31) {
                                enumC130866Dq = EnumC130866Dq.A0C;
                            } else if (iAzB != 32) {
                                switch (iAzB) {
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                        enumC130866Dq = EnumC130866Dq.A0E;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                        enumC130866Dq = EnumC130866Dq.A0F;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                        enumC130866Dq = EnumC130866Dq.A0L;
                                        break;
                                    default:
                                        enumC130866Dq = EnumC130866Dq.A03;
                                        break;
                                }
                            } else {
                                enumC130866Dq = EnumC130866Dq.A06;
                            }
                        }
                        c6fr.A01 = enumC130866Dq;
                        c6fr.A03 = (iAzB == 2 && zAc4) ? AbstractC93744aC.A06(this.A03).getString(2132022289) : null;
                        c6fr.A04 = iAzB != 2 ? iAzB == 26 : zAc4;
                        C6FT c6ft = (C6FT) this.A02.A00.get();
                        Context context4 = this.A00;
                        if (strAzS == null) {
                            C24750yX.A0F(strAzS);
                        }
                        c6fr.A00 = c6ft.A01(context4, fbUserSession2, capabilities, lA0b, lAYF, strAzS, strAYG, strAYH, strAXK, iAzB);
                        return c6fr;
                    }
                }, AnonymousClass687.A00, AnonymousClass688.A01});
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object[]) new C67T[]{new C67T(fbUserSession) { // from class: X.689
                    public final FbUserSession A00;
                    public final C273418w A01 = C273318u.A00(69242);

                    {
                        this.A00 = fbUserSession;
                    }

                    @Override // p000X.C67T
                    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                        String strBIV;
                        C24750yX.A0G(interfaceC165077nI, 1);
                        if (interfaceC165077nI.BZy(i) && interfaceC165077nI.AzC(i) == -2) {
                            final FbUserSession fbUserSession2 = this.A00;
                            if (C18N.A1X(C1CO.A08(), 36323801143399083L) && (strBIV = interfaceC165077nI.BIV(i)) != null) {
                                C131206Fh c131206Fh = new C131206Fh();
                                C130946Dy c130946Dy = C130946Dy.A00;
                                final C157167Yp c157167Yp = (C157167Yp) C273418w.A0D(this.A01);
                                C24750yX.A0C(interfaceC165077nI.AzS(i));
                                SpannableString spannableString = c157167Yp.A00;
                                if (spannableString == null || !C24750yX.areEqual(((HT1) C273418w.A0D(c157167Yp.A02)).A00.getConfiguration().locale, c157167Yp.A01)) {
                                    C0M4 c0m42 = c157167Yp.A02.A00;
                                    final String strA0k = AbstractC93744aC.A0k((Resources) c0m42.get(), 2132021482);
                                    String strA0b = AbstractC10760Rg.A0b(strBIV, strA0k, ' ');
                                    c157167Yp.A01 = ((HT1) c0m42.get()).A00.getConfiguration().locale;
                                    int iA08 = AbstractC18130li.A08(strA0b, strA0k, 0, false);
                                    if (iA08 <= -1) {
                                        throw AnonymousClass001.A0P("Could not find learn more CTA in String");
                                    }
                                    spannableString = new SpannableString(strA0b);
                                    C99o c99o = new C99o(strA0k) { // from class: X.9W9
                                        @Override // p000X.C99o, android.text.style.URLSpan, android.text.style.ClickableSpan
                                        public void onClick(View view) {
                                            C24750yX.A0G(view, 0);
                                            super.onClick(view);
                                            FbUserSession fbUserSession3 = fbUserSession2;
                                            Context context4 = view.getContext();
                                            C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                                            C24750yX.A0F(context4);
                                            c187228rQA0c.A04(context4, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/2751245661706174?ref=learn_more"), fbUserSession3, EnumC93794aH.A0F);
                                        }
                                    };
                                    c99o.A03 = false;
                                    spannableString.setSpan(c99o, iA08, strA0k.length() + iA08, 17);
                                    c157167Yp.A00 = spannableString;
                                }
                                c131206Fh.A01(c130946Dy, new C130956Dz(spannableString));
                                return c131206Fh;
                            }
                        }
                        return null;
                    }
                }, new C67T(fbUserSession, context3) { // from class: X.68A
                    public final Context A00;
                    public final FbUserSession A01;

                    {
                        this.A00 = context3;
                        this.A01 = fbUserSession;
                    }

                    @Override // p000X.C67T
                    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                        C24750yX.A0G(interfaceC165077nI, 1);
                        if (!interfaceC165077nI.BZy(i) || interfaceC165077nI.AzB(i) != 15) {
                            return null;
                        }
                        C157117Yd c157117Yd = (C157117Yd) AbstractC272018e.A05(163874);
                        String strAzS = interfaceC165077nI.AzS(i);
                        C24750yX.A0F(strAzS);
                        C24750yX.A0G(strAzS, 0);
                        c157117Yd.A01 = strAzS;
                        c157117Yd.A02 = interfaceC165077nI.BIV(i);
                        C131206Fh c131206Fh = new C131206Fh();
                        C130946Dy c130946Dy = C130946Dy.A00;
                        Context context4 = this.A00;
                        FbUserSession fbUserSession2 = this.A01;
                        SpannableStringBuilder spannableStringBuilder = c157117Yd.A00;
                        if (spannableStringBuilder == null) {
                            C32772FbK c32772FbK = (C32772FbK) AbstractC272018e.A07(context4, 98488);
                            String str = c157117Yd.A01;
                            String str2 = c157117Yd.A02;
                            String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(c32772FbK.A02), 2132021312);
                            String strA00 = C18M.A00(28);
                            if (AbstractC18130li.A08(AbstractC10760Rg.A0k(str2, System.getProperty(strA00), strA0k), strA0k, 0, false) <= -1) {
                                throw AnonymousClass001.A0P("Could not find update CTA in String");
                            }
                            if (str.length() == 0 || str2 == null || str2.length() == 0) {
                                spannableStringBuilder = new SpannableStringBuilder(AbstractC93744aC.A0l(AbstractC93744aC.A06(c32772FbK.A02), "", 2132021070));
                            } else {
                                spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append((CharSequence) AbstractC93744aC.A0l(AbstractC93744aC.A06(c32772FbK.A02), "", 2132021070));
                                spannableStringBuilder.append((CharSequence) System.getProperty(strA00));
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) strA0k);
                                FG8 fg8 = new FG8(fbUserSession2, c32772FbK, strA0k, str);
                                fg8.A03 = false;
                                Typeface typeface = Typeface.DEFAULT;
                                C24750yX.A0D(typeface);
                                ((C99o) fg8).A01 = typeface;
                                spannableStringBuilder.setSpan(fg8, 0, spannableStringBuilder.length(), 18);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), 0, length, 18);
                            }
                            c157117Yd.A00 = spannableStringBuilder;
                        }
                        c131206Fh.A01(c130946Dy, new C130956Dz(spannableStringBuilder));
                        return c131206Fh;
                    }
                }, C68B.A00, new C67T(fbUserSession) { // from class: X.68C
                    public final FbUserSession A00;
                    public final C273418w A01 = C273318u.A00(99724);

                    {
                        this.A00 = fbUserSession;
                    }

                    @Override // p000X.C67T
                    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                        C24750yX.A0G(interfaceC165077nI, 1);
                        int iAzI = interfaceC165077nI.AzI(i);
                        if (((iAzI & 1) != 1 || (iAzI & 3) == 3 || C18N.A1X(C1CO.A08(), 36323023753596645L)) && !(interfaceC165077nI.BcE(i) && C6DK.A02(interfaceC165077nI, i))) {
                            return null;
                        }
                        C131206Fh c131206Fh = new C131206Fh();
                        C130946Dy c130946Dy = C130946Dy.A00;
                        C34097G4y c34097G4y = (C34097G4y) C273418w.A0D(this.A01);
                        SpannableString spannableString = c34097G4y.A00;
                        if (spannableString == null || !C24750yX.areEqual(((HT1) C273418w.A0D(c34097G4y.A04)).A00.getConfiguration().locale, c34097G4y.A01)) {
                            String strA00 = AbstractC65092x8.A00(c34097G4y.A02, (C02P) C273418w.A0D(c34097G4y.A06), (C45661za) C273418w.A0D(c34097G4y.A03));
                            C24750yX.A0C(strA00);
                            C0M4 c0m42 = c34097G4y.A04.A00;
                            String strA0l = AbstractC93744aC.A0l((Resources) c0m42.get(), strA00, 2132034970);
                            C24750yX.A0C(strA0l);
                            String string = ((Resources) c0m42.get()).getString(2132034952, strA00, strA0l);
                            C24750yX.A0C(string);
                            c34097G4y.A01 = ((HT1) c0m42.get()).A00.getConfiguration().locale;
                            int iA08 = AbstractC18130li.A08(string, strA0l, 0, false);
                            if (iA08 <= -1) {
                                throw AnonymousClass001.A0P("Could not find update CTA in String");
                            }
                            spannableString = new SpannableString(string);
                            FG7 fg7 = new FG7(c34097G4y, strA0l);
                            fg7.A03 = false;
                            spannableString.setSpan(fg7, iA08, strA0l.length() + iA08, 17);
                            c34097G4y.A00 = spannableString;
                        }
                        c131206Fh.A01(c130946Dy, new C130956Dz(spannableString));
                        return c131206Fh;
                    }
                }, ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325493360450094L) ? null : C21408ALo.A00});
                builder.addAll(iterableA1H);
                builder.addAll(listA0C2);
                final ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                C273318u.A06(interfaceC76673fl, 69024);
                Context context4 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
                C09H c09hA1O = AbstractC16950jO.A1O();
                zA1J = threadKey.A1J();
                if (zA1J) {
                    c09hA1O.add(C159527du.A00);
                }
                if (threadKey.A1P()) {
                    c09hA1O.add(new C28479DbV(context3, fbUserSession, threadKey));
                }
                zA13 = threadKey.A13();
                if (zA13) {
                    c09hA1O.add(new C28478DbU(fbUserSession, threadKey));
                }
                zA0q = ThreadKey.A0q(threadKey);
                if (zA0q) {
                    c09hA1O.add(new C1926896s(fbUserSession, context3));
                }
                final C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
                InterfaceC163157jz interfaceC163157jz = new InterfaceC163157jz(c09hA1P) { // from class: X.68E
                    public final List A00;

                    {
                        this.A00 = c09hA1P;
                    }

                    @Override // p000X.InterfaceC163157jz
                    public List Cj5(Context context5, InterfaceC21890AcA interfaceC21890AcA, C6D4 c6d4, List list) {
                        C24750yX.A0G(list, 3);
                        Iterator it = this.A00.iterator();
                        while (it.hasNext()) {
                            list = ((InterfaceC163157jz) it.next()).Cj5(context5, interfaceC21890AcA, c6d4, list);
                        }
                        return list;
                    }
                };
                if (((C34331dm) c67h.A02.A00.get()).A03(fbUserSession, 48)) {
                    if (!threadKey.A12()) {
                        if (zA13) {
                            C272118f.A01(67762);
                        }
                        if (zA0q) {
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                final C68F c68f = new C68F(context4, fbUserSession, interfaceC163157jz, z, !((C1YA) c67h.A06.A00.get()).A00());
                byte b = 0;
                if (!zA15) {
                    C68G[] c68gArr = new C68G[36];
                    C68H c68h = C68H.A00;
                    C68J c68j = C68J.A00;
                    if (!((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36321005119095860L)) {
                        c68j = null;
                    }
                    C68L c68l = C68L.A00;
                    C68G c68g4 = new C68G(context3, fbUserSession, threadKey) { // from class: X.68N
                        public final FbUserSession A00;
                        public final C273418w A01;
                        public final ThreadKey A02;
                        public final InterfaceC21907AcR A03 = C68O.A00;

                        {
                            this.A00 = fbUserSession;
                            this.A02 = threadKey;
                            this.A01 = C273318u.A01(context3, 67097);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                return null;
                            }
                            C6S6 c6s6 = C6S6.A00;
                            ThreadKey threadKey2 = this.A02;
                            Integer numA00 = c6s6.A00(threadKey2, c6dj);
                            ImmutableList immutableListA00 = C6S7.A00(((C6D5) this.A01.A00.get()).A08(this.A00, interfaceC21890AcA, C5OR.A00(threadKey2)));
                            if (numA00 == null || !C6S8.A00(numA00)) {
                                return null;
                            }
                            return new C186338pp(threadKey2, immutableListA00, numA00);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C68P c68p = C68P.A00;
                    C68R c68r = C68R.A00;
                    final InterfaceC163117jv interfaceC163117jv2 = c67h.A0E;
                    C68G c68g5 = new C68G(fbUserSession, threadKey, interfaceC163117jv2) { // from class: X.68T
                        public final ThreadKey A00;
                        public final InterfaceC163117jv A01;
                        public final C0K4 A02;
                        public final FbUserSession A03;
                        public final InterfaceC21907AcR A04;

                        {
                            C24750yX.A0G(interfaceC163117jv2, 3);
                            this.A03 = fbUserSession;
                            this.A00 = threadKey;
                            this.A01 = interfaceC163117jv2;
                            this.A04 = C68U.A00;
                            this.A02 = AnonymousClass016.A01(C68V.A00);
                        }

                        private final C130906Du A00(String str, String str2, String str3) {
                            return new C130906Du((str2 == null || str2.length() == 0) ? null : AbstractC93754aD.A0H(str2, this.A02), (str3 == null || str3.length() == 0) ? null : AbstractC93754aD.A0H(str3, this.A02), null, null, null, str);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A04;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r30v0, types: [X.6DJ] */
                        /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
                        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
                        /* JADX WARN: Type inference failed for: r6v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
                            Integer nullableInteger;
                            Integer nullableInteger2;
                            String string;
                            C139886ge c139886ge;
                            List listA0j;
                            String string2;
                            String string3;
                            String string4;
                            ?? A1R;
                            String strA0A;
                            C7AH c7ahA0D;
                            AbstractC187648sH abstractC187648sHA02;
                            C7A7 c7a7;
                            C7AH c7ahA0D2;
                            C7AH c7ahA0D3;
                            C7AJ c7ajA0D;
                            C7A7 c7a7A0D;
                            C7A7 c7a7A0D2;
                            String strA0A2;
                            C7A7 c7a7A0D3;
                            String strA0A3;
                            C139056fG c139056fGAgD;
                            C7GM c7gmA0D;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (((nullableInteger = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger.intValue() == 1) || ((nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger2.intValue() == 10))) {
                                    if (this.A00.A15()) {
                                        int i2 = 0;
                                        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                                        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c7gmA0D = c139056fGAgD.A0D()) == null) {
                                            A1R = C17700kr.A00;
                                        } else {
                                            ImmutableList immutableListA07 = c7gmA0D.A07("list", C7GL.class);
                                            A1R = AnonymousClass177.A1R(immutableListA07);
                                            Iterator it = immutableListA07.iterator();
                                            while (it.hasNext()) {
                                                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) it.next();
                                                A1R.add(abstractC187648sH != null ? new C139066fH(abstractC187648sH.A00) : null);
                                            }
                                        }
                                        if (A1R.isEmpty()) {
                                            return null;
                                        }
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 37);
                                        Integer num = (nullableInteger3 == null || nullableInteger3.intValue() != 3009) ? C0RG.A01 : C0RG.A00;
                                        for (C139066fH c139066fH : A1R) {
                                            int i3 = i2 + 1;
                                            C139886ge c139886ge2 = null;
                                            if (c139066fH != null && (c7ahA0D3 = c139066fH.A0D()) != null && (c7ajA0D = c7ahA0D3.A0D()) != null && ((((c7a7A0D = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D.A0A("url")) != null) || ((c7a7A0D2 = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D2.A0A("url_fallback")) != null)) && (c7a7A0D3 = c7ajA0D.A0D()) != null && (strA0A3 = c7a7A0D3.A0A("mime_type")) != null)) {
                                                JSONObject jSONObject = c7ajA0D.A00;
                                                int iOptInt = jSONObject.optInt(Property.ICON_TEXT_FIT_WIDTH);
                                                int iOptInt2 = jSONObject.optInt(Property.ICON_TEXT_FIT_HEIGHT);
                                                if (strA0A3.startsWith("image/")) {
                                                    C130776Dg c130776Dg = new C130776Dg();
                                                    c130776Dg.A0F = strA0A3;
                                                    c130776Dg.A02 = iOptInt;
                                                    c130776Dg.A01 = iOptInt2;
                                                    c130776Dg.A0G = strA0A2;
                                                    c139886ge2 = new C139886ge(new Photo(c130776Dg));
                                                }
                                            }
                                            InterfaceC1519178w interfaceC1519178wA03 = C6S9.A03(c139066fH);
                                            String strA0A4 = (c139066fH == null || (c7ahA0D2 = c139066fH.A0D()) == null) ? null : c7ahA0D2.A0A("title");
                                            if (strA0A4 == null) {
                                                strA0A4 = "";
                                            }
                                            if (c139066fH == null || (c7ahA0D = c139066fH.A0D()) == null || (abstractC187648sHA02 = c7ahA0D.A02(C153527Fr.class, "favicon")) == null || ((strA0A = (c7a7 = new C7A7(abstractC187648sHA02.A00)).A0A("url")) == null && (strA0A = c7a7.A0A("url_fallback")) == null)) {
                                                strA0A = "";
                                            }
                                            arrayListA0t.add(i2, new C194929Hh(interfaceC1519178wA03, c139886ge2, num, strA0A4, "", strA0A, c139886ge2 != null ? c139886ge2.A00.A0G : null, null, C17700kr.A00, i2));
                                            i2 = i3;
                                        }
                                        return new C9IU(arrayListA0t, 11);
                                    }
                                    ECS ecs2 = (ECS) this.A01.AWM(interfaceC165077nI, i);
                                    if (ecs2 == null || C18N.A04(ecs2) == 0) {
                                        return null;
                                    }
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    int iA04 = C18N.A04(ecs2);
                                    for (int i4 = 0; i4 < iA04; i4++) {
                                        String string5 = ecs2.mResultSet.getString(i4, 5);
                                        if ((string5 == null && (string5 = ecs2.mResultSet.getString(i4, 6)) == null) || (string = ecs2.mResultSet.getString(i4, 8)) == null) {
                                            c139886ge = null;
                                        } else {
                                            C130776Dg c130776Dg2 = new C130776Dg();
                                            c130776Dg2.A00(ecs.mResultSet.getString(0, 171));
                                            c130776Dg2.A0F = string;
                                            c130776Dg2.A02 = C18P.A03(ecs.mResultSet.getNullableInteger(0, 33));
                                            Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(0, 34);
                                            c130776Dg2.A01 = nullableInteger4 != null ? nullableInteger4.intValue() : 0;
                                            c130776Dg2.A0G = string5;
                                            c139886ge = new C139886ge(new Photo(c130776Dg2));
                                        }
                                        String string6 = ecs2.mResultSet.getString(i4, 39);
                                        C130906Du c130906DuA00 = string6 != null ? A00(string6, ecs2.mResultSet.getString(i4, 41), ecs2.mResultSet.getString(i4, 45)) : null;
                                        Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(0, 37);
                                        Integer num2 = (nullableInteger5 == null || nullableInteger5.intValue() != 3009) ? C0RG.A01 : C0RG.A00;
                                        if (c130906DuA00 == null) {
                                            String string7 = ecs2.mResultSet.getString(i4, 20);
                                            C186418px c186418px = null;
                                            if (string7 != null && (string4 = ecs2.mResultSet.getString(i4, 19)) != null) {
                                                c186418px = new C186418px(A00(string7, ecs2.mResultSet.getString(i4, 42), ecs2.mResultSet.getString(i4, 46)), string4);
                                            }
                                            String string8 = ecs2.mResultSet.getString(i4, 24);
                                            C186418px c186418px2 = null;
                                            if (string8 != null && (string3 = ecs2.mResultSet.getString(i4, 23)) != null) {
                                                c186418px2 = new C186418px(A00(string8, ecs2.mResultSet.getString(i4, 43), ecs2.mResultSet.getString(i4, 47)), string3);
                                            }
                                            String string9 = ecs2.mResultSet.getString(i4, 28);
                                            C186418px c186418px3 = null;
                                            if (string9 != null && (string2 = ecs2.mResultSet.getString(i4, 27)) != null) {
                                                c186418px3 = new C186418px(A00(string9, ecs2.mResultSet.getString(i4, 44), ecs2.mResultSet.getString(i4, 48)), string2);
                                            }
                                            listA0j = AbstractC12100Xa.A0j(AbstractC16250gj.A1H(c186418px, c186418px2, c186418px3));
                                        } else {
                                            listA0j = C17700kr.A00;
                                        }
                                        long j = ecs2.mResultSet.getLong(i4, 3);
                                        String string10 = ecs2.mResultSet.getString(i4, 15);
                                        String str = "";
                                        if (string10 == null) {
                                            string10 = "";
                                        }
                                        String string11 = ecs2.mResultSet.getString(i4, 16);
                                        if (string11 == null) {
                                            string11 = "";
                                        }
                                        String string12 = ecs2.mResultSet.getString(i4, 34);
                                        if (string12 != null || (string12 = ecs2.mResultSet.getString(i4, 35)) != null) {
                                            str = string12;
                                        }
                                        arrayListA0t2.add(i4, new C194929Hh(c130906DuA00, c139886ge, num2, string10, string11, str, ecs2.mResultSet.getString(i4, 5), ecs2.mResultSet.getString(i4, 17), listA0j, j));
                                    }
                                    return new C9IU(arrayListA0t2, 11);
                                }
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C68W c68w = C68W.A00;
                    C68Y c68y = C68Y.A00;
                    c67h.A05.A00.get();
                    C68G c68g6 = C1280461i.A00(fbUserSession, threadKey) ? new C68G(fbUserSession, context3) { // from class: X.6R8
                        public final Context A00;
                        public final C273418w A01;
                        public final FbUserSession A02;
                        public final InterfaceC21907AcR A03 = C1297869d.A00;

                        {
                            this.A02 = fbUserSession;
                            this.A00 = context3;
                            this.A01 = C273318u.A01(context3, 67172);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(c6d4, 6);
                            if (!interfaceC165077nI.D7u(i) || interfaceC165077nI.BcD(i) || interfaceC165077nI.BV5(i)) {
                                return null;
                            }
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (C18N.A04(ecs) != 0 && c6dj.AZp(0) == 7 && ecs.mResultSet.getNullableLong(0, 101) != null) {
                                    return null;
                                }
                            }
                            C7M9 c7m9 = new C7M9();
                            Context context5 = this.A00;
                            c7m9.A01 = C18N.A0t(context5, 2132023501);
                            c7m9.A00 = C18N.A0t(context5, 2132023500);
                            ((C6DW) C273418w.A0D(this.A01)).A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, c7m9, i, c6d4.A01);
                            c7m9.A03 = C5W1.A02;
                            return new C186288pk(new C142646ln(c7m9));
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    } : null;
                    C1295068b c1295068b = C1295068b.A00;
                    C1295268d c1295268d = C1295268d.A00;
                    final C1295468f c1295468f = new C1295468f(c67h.A0F);
                    C68G c68g7 = new C68G(fbUserSession, c1295468f) { // from class: X.68g
                        public final C1295468f A00;
                        public final FbUserSession A01;
                        public final InterfaceC21907AcR A02 = C5WK.A00;

                        {
                            this.A01 = fbUserSession;
                            this.A00 = c1295468f;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A02;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            AbstractC187648sH abstractC187648sHA02;
                            EnumC113145Sj enumC113145SjA00;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC163177k1, 5);
                            Object objB8s = interfaceC163177k1.B8s();
                            if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(C1284062x.class, "power_up")) == null || (enumC113145SjA00 = AbstractC156437Vd.A00(new C153427Fh(abstractC187648sHA02.A00))) == null) {
                                return null;
                            }
                            return new C131036Em(this.A00.A00(interfaceC165077nI, new C6DP(), i), enumC113145SjA00);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    final InterfaceC163117jv interfaceC163117jv3 = c67h.A0K;
                    C68G c68g8 = new C68G(interfaceC163117jv3) { // from class: X.68h
                        public final InterfaceC163117jv A00;
                        public final InterfaceC21907AcR A01;

                        {
                            C24750yX.A0G(interfaceC163117jv3, 1);
                            this.A00 = interfaceC163117jv3;
                            this.A01 = C5WU.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C7AK c7akBFf;
                            String strA0B;
                            String strA0A;
                            Boolean nullableBoolean;
                            Integer numA00;
                            long jOptLong;
                            C24750yX.A0G(c186328po, 0);
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(interfaceC163177k1, 5);
                            C24750yX.A0G(c6d4, 6);
                            Integer numBAD = interfaceC165077nI.BAD(i);
                            if (numBAD == null || numBAD.intValue() != 1) {
                                InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
                                if (interfaceC113135SiB8s != null && (c7akBFf = interfaceC113135SiB8s.BFf()) != null) {
                                    strA0B = c7akBFf.A0B("sticker_pack_id");
                                    strA0A = c7akBFf.A0A("sticker_id");
                                    if (strA0A == null) {
                                        strA0A = "";
                                    }
                                    nullableBoolean = c6dj != 0 ? ((ECS) c6dj).mResultSet.getNullableBoolean(0, 206) : null;
                                    String strA0A2 = c7akBFf.A0A("avatar_style");
                                    numA00 = strA0A2 != null ? AbstractC141346jQ.A00(strA0A2) : null;
                                    jOptLong = c7akBFf.A00.optLong("avatar_revision_id");
                                    return new StickerPackMetadata(nullableBoolean, numA00, Long.valueOf(jOptLong), strA0B, strA0A, c7akBFf.A0A("media_template_key_id"), c7akBFf.A0C("is_unlockable"));
                                }
                                return null;
                            }
                            C6DJ c6dj2 = (C6DJ) this.A00.AWM(interfaceC165077nI, i);
                            if (c6dj2 != null) {
                                C130766Df c130766Df = (C130766Df) c6dj2;
                                if (C18N.A04(c130766Df) != 0) {
                                    ReadOnlyMessageMetadataDataclassAdapter readOnlyMessageMetadataDataclassAdapter = c130766Df.A00;
                                    if (readOnlyMessageMetadataDataclassAdapter == null) {
                                        readOnlyMessageMetadataDataclassAdapter = new ReadOnlyMessageMetadataDataclassAdapter();
                                        c130766Df.A00 = readOnlyMessageMetadataDataclassAdapter;
                                    }
                                    InterfaceC113135Si interfaceC113135Si = (InterfaceC113135Si) readOnlyMessageMetadataDataclassAdapter.getNullableAdaptedObject(0, new C63842us(c130766Df, 8));
                                    if (interfaceC113135Si != null && (c7akBFf = interfaceC113135Si.BFf()) != null) {
                                        strA0B = c7akBFf.A0B("sticker_pack_id");
                                        strA0A = c7akBFf.A0A("sticker_id");
                                        if (strA0A == null) {
                                            strA0A = "";
                                        }
                                        String strA0A3 = c7akBFf.A0A("avatar_style");
                                        numA00 = strA0A3 != null ? AbstractC141346jQ.A00(strA0A3) : null;
                                        jOptLong = c7akBFf.A00.optLong("avatar_revision_id");
                                        nullableBoolean = c130766Df.mResultSet.getNullableBoolean(0, 206);
                                        return new StickerPackMetadata(nullableBoolean, numA00, Long.valueOf(jOptLong), strA0B, strA0A, c7akBFf.A0A("media_template_key_id"), c7akBFf.A0C("is_unlockable"));
                                    }
                                }
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    c67h.A0B.A00.get();
                    C68G c68g9 = new C68G() { // from class: X.68i
                        public final InterfaceC21907AcR A00 = C1295868j.A00;

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A00;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C6DZ c6dz = C6DZ.A00;
                            if (interfaceC165077nI.B5k(i) == null) {
                                return null;
                            }
                            return c6dz;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    final InterfaceC163117jv interfaceC163117jv4 = c67h.A0G;
                    C68G c68g10 = new C68G(context3, fbUserSession, threadKey, interfaceC163117jv4) { // from class: X.68k
                        public final C273418w A00;
                        public final ThreadKey A01;
                        public final InterfaceC163117jv A02;
                        public final FbUserSession A03;
                        public final InterfaceC21907AcR A04;

                        {
                            C24750yX.A0G(interfaceC163117jv4, 4);
                            this.A03 = fbUserSession;
                            this.A01 = threadKey;
                            this.A02 = interfaceC163117jv4;
                            this.A04 = C1296068l.A00;
                            this.A00 = C273318u.A01(context3, 67097);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A04;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            ImmutableList immutableListM410of;
                            C24750yX.A0G(c186328po, 0);
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(interfaceC163177k1, 5);
                            C24750yX.A0G(c6d4, 6);
                            if (interfaceC165077nI.Akz(i) == 0 || interfaceC165077nI.BcD(i) || interfaceC165077nI.BZy(i)) {
                                return null;
                            }
                            ECS ecs = (ECS) this.A02.AWM(interfaceC165077nI, i);
                            String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
                            C0M4 c0m42 = this.A00.A00;
                            c0m42.get();
                            int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
                            int iA00 = -1;
                            if (iA01 == -1) {
                                c0m42.get();
                                iA00 = C6D5.A00(interfaceC161537hH, strValueOf);
                            }
                            C6D5 c6d5 = (C6D5) c0m42.get();
                            int i2 = c6d4.A01;
                            Integer num = (interfaceC165077nI.BA8(i) == null || c6d5.A0B(interfaceC161537hH, interfaceC21890AcA, iA01, iA00, i2)) ? C0RG.A01 : C0RG.A00;
                            if (ecs == null || ecs.mResultSet.getCount() <= 0) {
                                immutableListM410of = ImmutableList.m410of();
                            } else {
                                boolean zA152 = this.A01.A15();
                                int count = ecs.mResultSet.getCount();
                                if (zA152) {
                                    count--;
                                }
                                C066307b c066307bA09 = AbstractC066207a.A09(0, count);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                Iterator it = c066307bA09.iterator();
                                while (it.hasNext()) {
                                    int iA002 = ((AbstractC09700Me) it).A00();
                                    String string = ecs.mResultSet.getString(iA002, 3);
                                    if (string != null) {
                                        long j = ecs.mResultSet.getLong(iA002, 2);
                                        C113905Vz c113905Vz = new C113905Vz();
                                        String string2 = ecs.mResultSet.getString(iA002, 0);
                                        C24750yX.A0C(string2);
                                        c113905Vz.A08 = string2;
                                        c113905Vz.A02 = string;
                                        ((AbstractC187598s8) c113905Vz).A02 = j;
                                        c113905Vz.A0G = ((C6D5) c0m42.get()).A0B(interfaceC161537hH, interfaceC21890AcA, iA01, iA00, i2);
                                        C6FN c6fn = C6FN.A00;
                                        C24750yX.A0G(num, 0);
                                        c113905Vz.A01(c6fn, new C6FO(num));
                                        builder2.add((Object) new C5W2(c113905Vz));
                                    }
                                }
                                immutableListM410of = builder2.build();
                            }
                            C24750yX.A0C(immutableListM410of);
                            return new C6EC(immutableListM410of, interfaceC165077nI.Awn(i), interfaceC165077nI.Akz(i), interfaceC165077nI.BCz(i), false);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C68G c68g11 = new C68G(interfaceC163117jv3) { // from class: X.68m
                        public final InterfaceC163117jv A00;
                        public final InterfaceC21907AcR A01;

                        {
                            C24750yX.A0G(interfaceC163117jv3, 1);
                            this.A00 = interfaceC163117jv3;
                            this.A01 = C1296268n.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            Integer numBAD = interfaceC165077nI.BAD(i);
                            Object obj = c6dj;
                            if (numBAD != null) {
                                obj = c6dj;
                                if (numBAD.intValue() == 1) {
                                    obj = (C6DJ) this.A00.AWM(interfaceC165077nI, i);
                                }
                            }
                            if (obj == null) {
                                return null;
                            }
                            ECS ecs = (ECS) obj;
                            if (ecs.mResultSet.getCount() == 0) {
                                return null;
                            }
                            int iAzB = interfaceC165077nI.AzB(i);
                            String string = ecs.mResultSet.getString(0, 93);
                            if (iAzB == 47 || string == null) {
                                return null;
                            }
                            return new C9IP(string);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C1296368o c1296368o = C1296368o.A00;
                    c67h.A0D.A00.get();
                    if (C1296568q.A00(threadKey)) {
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323023753596645L)) {
                            c1296368o = null;
                        }
                        C1296668r c1296668r = C1296668r.A00;
                        if (!((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325484769925666L)) {
                            c1296668r = null;
                        }
                        C1296868t c1296868t = C1296868t.A00;
                        C68G c68g12 = new C68G(fbUserSession, context3) { // from class: X.68v
                            public final FbUserSession A00;
                            public final C273418w A01;
                            public final InterfaceC21907AcR A02 = C1297168w.A00;

                            {
                                this.A00 = fbUserSession;
                                this.A01 = C273318u.A01(context3, 66326);
                            }

                            @NeverInline
                            public static final C7GN A00(InterfaceC114275Yq interfaceC114275Yq) {
                                C139066fH c139066fHA0E;
                                AbstractC187648sH abstractC187648sHA02;
                                C139056fG c139056fGAgD = interfaceC114275Yq.AgD();
                                if (c139056fGAgD == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (abstractC187648sHA02 = c139066fHA0E.A02(C139166fR.class, "music_preview")) == null) {
                                    return null;
                                }
                                return new C7GN(abstractC187648sHA02.A00);
                            }

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A02;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p000X.C68G
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                InterfaceC114275Yq interfaceC114275YqBPU;
                                ImmutableList immutableListA04;
                                if (c6dj != 0 && ((ECS) c6dj).mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (interfaceC114275YqBPU = c6dj.BPU()) != null) {
                                    C7GN c7gnA00 = A00(interfaceC114275YqBPU);
                                    String strA0B = c7gnA00 != null ? c7gnA00.A0B("music_preview_url") : null;
                                    C7GN c7gnA002 = A00(interfaceC114275YqBPU);
                                    String strA0B2 = c7gnA002 != null ? c7gnA002.A0B("music_preview_url_type") : null;
                                    C7GN c7gnA003 = A00(interfaceC114275YqBPU);
                                    String strA0j = (c7gnA003 == null || (immutableListA04 = c7gnA003.A04("music_preview_country_restrictions")) == null) ? null : C18O.A0j(" ", immutableListA04, null);
                                    if (strA0B != null && strA0B2 != null && !AnonymousClass832.A01((AnonymousClass832) C273418w.A0D(this.A01), strA0j)) {
                                        return new C82M(strA0B, strA0B2, strA0j);
                                    }
                                }
                                return null;
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                        C1297268x c1297268x = C1297268x.A00;
                        C68G c68g13 = new C68G(fbUserSession) { // from class: X.68z
                            public final FbUserSession A00;
                            public final InterfaceC21907AcR A01 = AnonymousClass690.A00;

                            {
                                this.A00 = fbUserSession;
                            }

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A01;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p000X.C68G
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                    return null;
                                }
                                return C138786ek.A00.A01(c6dj);
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                        AnonymousClass691 anonymousClass691 = AnonymousClass691.A00;
                        C68G c68g14 = new C68G() { // from class: X.693
                            public final InterfaceC21907AcR A00 = C5WO.A00;

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A00;
                            }

                            @Override // p000X.C68G
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                C24750yX.A0G(interfaceC163177k1, 5);
                                return AbstractC113195Sq.A02(interfaceC163177k1.B8s());
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                        C68G c68g15 = new C68G() { // from class: X.694
                            public final InterfaceC21907AcR A00 = C5WQ.A00;

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A00;
                            }

                            @Override // p000X.C68G
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                C190878yk c190878ykB2Q;
                                C24750yX.A0G(interfaceC163177k1, 5);
                                InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
                                if (interfaceC113135SiB8s == null || (c190878ykB2Q = interfaceC113135SiB8s.B2Q()) == null) {
                                    return null;
                                }
                                return new NoteMetadata(c190878ykB2Q);
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                        if (((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325579259206281L)) {
                            final boolean zAc4 = ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325579259206281L);
                            c68g3 = new C68G(context3, fbUserSession, threadKey, zAc4) { // from class: X.96t
                                public final FbUserSession A00;
                                public final C273418w A01;
                                public final ThreadKey A02;
                                public final boolean A03;
                                public final InterfaceC21907AcR A04 = C97Z.A00;

                                {
                                    this.A00 = fbUserSession;
                                    this.A02 = threadKey;
                                    this.A03 = zAc4;
                                    this.A01 = C273318u.A01(context3, 67097);
                                }

                                @Override // p000X.C68G
                                public InterfaceC21907AcR Auz() {
                                    return this.A04;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p000X.C68G
                                public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                    C24750yX.A0G(interfaceC21890AcA, 3);
                                    if (!this.A03 && (c6dj == 0 || C18N.A04((ECS) c6dj) == 0 || c6dj.AZp(0) != 7)) {
                                        return null;
                                    }
                                    int iA00 = C5OR.A00(this.A02);
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    int iA04 = C18N.A04((ECS) interfaceC21890AcA);
                                    for (int i2 = 0; i2 < iA04; i2++) {
                                        builder2.add((Object) ((C6D5) C273418w.A0D(this.A01)).A0A(interfaceC21890AcA, i2, iA00));
                                    }
                                    return new C9IU(C1C4.A01(builder2), 6);
                                }

                                @Override // p000X.C68G
                                public Integer BAX() {
                                    return null;
                                }
                            };
                        } else {
                            c68g3 = null;
                        }
                        System.arraycopy(new C68G[]{c68h, c68j, c68l, c68g4, c68p, c68r, c68g5, c68w, c68y, c68g6, c1295068b, c1295268d, c68g7, c68g8, c68g9, c68g10, c68g11, c1296368o, c1296668r, c1296868t, c68g12, c1297268x, c68g13, anonymousClass691, c68g14, c68g15, c68g3}, 0, c68gArr, 0, 27);
                        AnonymousClass695 anonymousClass695 = AnonymousClass695.A00;
                        AnonymousClass697 anonymousClass697 = AnonymousClass697.A00;
                        AnonymousClass698 anonymousClass698 = AnonymousClass698.A00;
                        C69A c69a = C69A.A00;
                        c67h.A04.A00.get();
                        if (!C5LG.A00(fbUserSession)) {
                            c69a = null;
                        }
                        C69C c69c = C69C.A00;
                        C69E c69e = C69E.A00;
                        C68G c68g16 = new C68G(context3) { // from class: X.69G
                            public final Context A00;
                            public final InterfaceC21907AcR A01 = C69H.A00;

                            {
                                this.A00 = context3;
                            }

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A01;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p000X.C68G
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                if (c6dj == 0) {
                                    return null;
                                }
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && C24750yX.areEqual(ecs.mResultSet.getString(0, 45), "XMA_OPEN_NATIVE")) {
                                    return AbstractC93764aE.A0G(this.A00);
                                }
                                return null;
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                        C69I c69i = C69I.A00;
                        if (!((C69K) c67h.A0C.A00.get()).A00(fbUserSession)) {
                            c69i = null;
                        }
                        System.arraycopy(new C68G[]{anonymousClass695, anonymousClass697, anonymousClass698, c69a, c69c, c69e, c68g16, c69i, new C21413ALt(context3)}, 0, c68gArr, 27, 9);
                        collectionA1F = AbstractC061004r.A0C(c68gArr);
                    }
                } else if (threadKey.A1S()) {
                    C68G[] c68gArr2 = new C68G[51];
                    C133936Qs c133936Qs = C133936Qs.A00;
                    C133946Qt c133946Qt = C133946Qt.A00;
                    C68G c68g17 = new C68G(context3, fbUserSession, threadKey) { // from class: X.68N
                        public final FbUserSession A00;
                        public final C273418w A01;
                        public final ThreadKey A02;
                        public final InterfaceC21907AcR A03 = C68O.A00;

                        {
                            this.A00 = fbUserSession;
                            this.A02 = threadKey;
                            this.A01 = C273318u.A01(context3, 67097);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                return null;
                            }
                            C6S6 c6s6 = C6S6.A00;
                            ThreadKey threadKey2 = this.A02;
                            Integer numA00 = c6s6.A00(threadKey2, c6dj);
                            ImmutableList immutableListA00 = C6S7.A00(((C6D5) this.A01.A00.get()).A08(this.A00, interfaceC21890AcA, C5OR.A00(threadKey2)));
                            if (numA00 == null || !C6S8.A00(numA00)) {
                                return null;
                            }
                            return new C186338pp(threadKey2, immutableListA00, numA00);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    final InterfaceC163117jv interfaceC163117jv5 = c67h.A0E;
                    C68G c68g18 = new C68G(fbUserSession, threadKey, interfaceC163117jv5) { // from class: X.68T
                        public final ThreadKey A00;
                        public final InterfaceC163117jv A01;
                        public final C0K4 A02;
                        public final FbUserSession A03;
                        public final InterfaceC21907AcR A04;

                        {
                            C24750yX.A0G(interfaceC163117jv5, 3);
                            this.A03 = fbUserSession;
                            this.A00 = threadKey;
                            this.A01 = interfaceC163117jv5;
                            this.A04 = C68U.A00;
                            this.A02 = AnonymousClass016.A01(C68V.A00);
                        }

                        private final C130906Du A00(String str, String str2, String str3) {
                            return new C130906Du((str2 == null || str2.length() == 0) ? null : AbstractC93754aD.A0H(str2, this.A02), (str3 == null || str3.length() == 0) ? null : AbstractC93754aD.A0H(str3, this.A02), null, null, null, str);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A04;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r30v0, types: [X.6DJ] */
                        /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
                        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
                        /* JADX WARN: Type inference failed for: r6v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
                            Integer nullableInteger;
                            Integer nullableInteger2;
                            String string;
                            C139886ge c139886ge;
                            List listA0j;
                            String string2;
                            String string3;
                            String string4;
                            ?? A1R;
                            String strA0A;
                            C7AH c7ahA0D;
                            AbstractC187648sH abstractC187648sHA02;
                            C7A7 c7a7;
                            C7AH c7ahA0D2;
                            C7AH c7ahA0D3;
                            C7AJ c7ajA0D;
                            C7A7 c7a7A0D;
                            C7A7 c7a7A0D2;
                            String strA0A2;
                            C7A7 c7a7A0D3;
                            String strA0A3;
                            C139056fG c139056fGAgD;
                            C7GM c7gmA0D;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (((nullableInteger = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger.intValue() == 1) || ((nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger2.intValue() == 10))) {
                                    if (this.A00.A15()) {
                                        int i2 = 0;
                                        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                                        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c7gmA0D = c139056fGAgD.A0D()) == null) {
                                            A1R = C17700kr.A00;
                                        } else {
                                            ImmutableList immutableListA07 = c7gmA0D.A07("list", C7GL.class);
                                            A1R = AnonymousClass177.A1R(immutableListA07);
                                            Iterator it = immutableListA07.iterator();
                                            while (it.hasNext()) {
                                                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) it.next();
                                                A1R.add(abstractC187648sH != null ? new C139066fH(abstractC187648sH.A00) : null);
                                            }
                                        }
                                        if (A1R.isEmpty()) {
                                            return null;
                                        }
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 37);
                                        Integer num = (nullableInteger3 == null || nullableInteger3.intValue() != 3009) ? C0RG.A01 : C0RG.A00;
                                        for (C139066fH c139066fH : A1R) {
                                            int i3 = i2 + 1;
                                            C139886ge c139886ge2 = null;
                                            if (c139066fH != null && (c7ahA0D3 = c139066fH.A0D()) != null && (c7ajA0D = c7ahA0D3.A0D()) != null && ((((c7a7A0D = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D.A0A("url")) != null) || ((c7a7A0D2 = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D2.A0A("url_fallback")) != null)) && (c7a7A0D3 = c7ajA0D.A0D()) != null && (strA0A3 = c7a7A0D3.A0A("mime_type")) != null)) {
                                                JSONObject jSONObject = c7ajA0D.A00;
                                                int iOptInt = jSONObject.optInt(Property.ICON_TEXT_FIT_WIDTH);
                                                int iOptInt2 = jSONObject.optInt(Property.ICON_TEXT_FIT_HEIGHT);
                                                if (strA0A3.startsWith("image/")) {
                                                    C130776Dg c130776Dg = new C130776Dg();
                                                    c130776Dg.A0F = strA0A3;
                                                    c130776Dg.A02 = iOptInt;
                                                    c130776Dg.A01 = iOptInt2;
                                                    c130776Dg.A0G = strA0A2;
                                                    c139886ge2 = new C139886ge(new Photo(c130776Dg));
                                                }
                                            }
                                            InterfaceC1519178w interfaceC1519178wA03 = C6S9.A03(c139066fH);
                                            String strA0A4 = (c139066fH == null || (c7ahA0D2 = c139066fH.A0D()) == null) ? null : c7ahA0D2.A0A("title");
                                            if (strA0A4 == null) {
                                                strA0A4 = "";
                                            }
                                            if (c139066fH == null || (c7ahA0D = c139066fH.A0D()) == null || (abstractC187648sHA02 = c7ahA0D.A02(C153527Fr.class, "favicon")) == null || ((strA0A = (c7a7 = new C7A7(abstractC187648sHA02.A00)).A0A("url")) == null && (strA0A = c7a7.A0A("url_fallback")) == null)) {
                                                strA0A = "";
                                            }
                                            arrayListA0t.add(i2, new C194929Hh(interfaceC1519178wA03, c139886ge2, num, strA0A4, "", strA0A, c139886ge2 != null ? c139886ge2.A00.A0G : null, null, C17700kr.A00, i2));
                                            i2 = i3;
                                        }
                                        return new C9IU(arrayListA0t, 11);
                                    }
                                    ECS ecs2 = (ECS) this.A01.AWM(interfaceC165077nI, i);
                                    if (ecs2 == null || C18N.A04(ecs2) == 0) {
                                        return null;
                                    }
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    int iA04 = C18N.A04(ecs2);
                                    for (int i4 = 0; i4 < iA04; i4++) {
                                        String string5 = ecs2.mResultSet.getString(i4, 5);
                                        if ((string5 == null && (string5 = ecs2.mResultSet.getString(i4, 6)) == null) || (string = ecs2.mResultSet.getString(i4, 8)) == null) {
                                            c139886ge = null;
                                        } else {
                                            C130776Dg c130776Dg2 = new C130776Dg();
                                            c130776Dg2.A00(ecs.mResultSet.getString(0, 171));
                                            c130776Dg2.A0F = string;
                                            c130776Dg2.A02 = C18P.A03(ecs.mResultSet.getNullableInteger(0, 33));
                                            Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(0, 34);
                                            c130776Dg2.A01 = nullableInteger4 != null ? nullableInteger4.intValue() : 0;
                                            c130776Dg2.A0G = string5;
                                            c139886ge = new C139886ge(new Photo(c130776Dg2));
                                        }
                                        String string6 = ecs2.mResultSet.getString(i4, 39);
                                        C130906Du c130906DuA00 = string6 != null ? A00(string6, ecs2.mResultSet.getString(i4, 41), ecs2.mResultSet.getString(i4, 45)) : null;
                                        Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(0, 37);
                                        Integer num2 = (nullableInteger5 == null || nullableInteger5.intValue() != 3009) ? C0RG.A01 : C0RG.A00;
                                        if (c130906DuA00 == null) {
                                            String string7 = ecs2.mResultSet.getString(i4, 20);
                                            C186418px c186418px = null;
                                            if (string7 != null && (string4 = ecs2.mResultSet.getString(i4, 19)) != null) {
                                                c186418px = new C186418px(A00(string7, ecs2.mResultSet.getString(i4, 42), ecs2.mResultSet.getString(i4, 46)), string4);
                                            }
                                            String string8 = ecs2.mResultSet.getString(i4, 24);
                                            C186418px c186418px2 = null;
                                            if (string8 != null && (string3 = ecs2.mResultSet.getString(i4, 23)) != null) {
                                                c186418px2 = new C186418px(A00(string8, ecs2.mResultSet.getString(i4, 43), ecs2.mResultSet.getString(i4, 47)), string3);
                                            }
                                            String string9 = ecs2.mResultSet.getString(i4, 28);
                                            C186418px c186418px3 = null;
                                            if (string9 != null && (string2 = ecs2.mResultSet.getString(i4, 27)) != null) {
                                                c186418px3 = new C186418px(A00(string9, ecs2.mResultSet.getString(i4, 44), ecs2.mResultSet.getString(i4, 48)), string2);
                                            }
                                            listA0j = AbstractC12100Xa.A0j(AbstractC16250gj.A1H(c186418px, c186418px2, c186418px3));
                                        } else {
                                            listA0j = C17700kr.A00;
                                        }
                                        long j = ecs2.mResultSet.getLong(i4, 3);
                                        String string10 = ecs2.mResultSet.getString(i4, 15);
                                        String str = "";
                                        if (string10 == null) {
                                            string10 = "";
                                        }
                                        String string11 = ecs2.mResultSet.getString(i4, 16);
                                        if (string11 == null) {
                                            string11 = "";
                                        }
                                        String string12 = ecs2.mResultSet.getString(i4, 34);
                                        if (string12 != null || (string12 = ecs2.mResultSet.getString(i4, 35)) != null) {
                                            str = string12;
                                        }
                                        arrayListA0t2.add(i4, new C194929Hh(c130906DuA00, c139886ge, num2, string10, string11, str, ecs2.mResultSet.getString(i4, 5), ecs2.mResultSet.getString(i4, 17), listA0j, j));
                                    }
                                    return new C9IU(arrayListA0t2, 11);
                                }
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C133956Qu c133956Qu = C133956Qu.A00;
                    final InterfaceC163117jv interfaceC163117jv6 = c67h.A0H;
                    C68G c68g19 = new C68G(context3, fbUserSession, interfaceC163117jv6) { // from class: X.6Qw
                        public final C273418w A00;
                        public final InterfaceC163117jv A01;
                        public final FbUserSession A02;
                        public final InterfaceC21907AcR A03;

                        {
                            C24750yX.A0G(interfaceC163117jv6, 3);
                            this.A02 = fbUserSession;
                            this.A01 = interfaceC163117jv6;
                            this.A00 = C273318u.A01(context3, 49497);
                            this.A03 = C133986Qx.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C6S2 c6s2;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            if (!(c6dj instanceof C130766Df) || (c6s2 = (C6S2) this.A01.AWM(interfaceC165077nI, i)) == null) {
                                return null;
                            }
                            C130766Df c130766Df = (C130766Df) c6dj;
                            if (C18N.A04(c130766Df) == 0 || c130766Df.AZp(0) != 7) {
                                return null;
                            }
                            C6GM c6gmA07 = ((C138696eb) C273418w.A0D(this.A00)).A07(c6s2, c130766Df);
                            C24750yX.A0C(c6gmA07);
                            return new C9IU(c6gmA07);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C133996Qy c133996Qy = C133996Qy.A00;
                    C6R0 c6r0 = C6R0.A00;
                    C6R1 c6r1 = C6R1.A00;
                    final boolean z2 = c67h.A09.A00.get() == C02P.A0D;
                    C68G c68g20 = new C68G(z2) { // from class: X.6R2
                        public final boolean A00;
                        public final InterfaceC21907AcR A01 = C68Z.A00;

                        {
                            this.A00 = z2;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
                                    String strAjB = c6dj.AjB();
                                    String string = ecs.mResultSet.getString(0, 105);
                                    if (strAjB != null) {
                                        try {
                                            Uri uriA04 = C0C4.A04(strAjB);
                                            C24750yX.A0F(uriA04);
                                            if (AbstractC139826gX.A03(uriA04) || AbstractC139826gX.A02(uriA04) || AbstractC139826gX.A05(uriA04) || AbstractC83543uH.A00(uriA04) || AbstractC83543uH.A02(uriA04)) {
                                                if (string == null || string.length() == 0 || !this.A00) {
                                                    string = null;
                                                }
                                                return new C186428py(null, string, 1);
                                            }
                                        } catch (SecurityException unused) {
                                        }
                                    }
                                }
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C1295068b c1295068b2 = C1295068b.A00;
                    C6R3 c6r3 = C6R3.A00;
                    C1296668r c1296668r2 = C1296668r.A00;
                    if (!((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325484769925666L)) {
                        c1296668r2 = null;
                    }
                    final C1295468f c1295468f2 = new C1295468f(c67h.A0F);
                    final C6R4 c6r4 = C6R4.A00;
                    C68G c68g21 = new C68G(fbUserSession, c1295468f2, c6r4) { // from class: X.6R5
                        public final C1295468f A00;
                        public final InterfaceC164397m6 A01;
                        public final FbUserSession A02;
                        public final InterfaceC21907AcR A03;

                        {
                            C24750yX.A0G(c6r4, 3);
                            this.A02 = fbUserSession;
                            this.A00 = c1295468f2;
                            this.A01 = c6r4;
                            this.A03 = C5WK.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            EnumC113145Sj enumC113145SjA00 = EnumC113145Sj.A00.A00(interfaceC165077nI.B6m(i));
                            if (enumC113145SjA00 == EnumC113145Sj.A0J || enumC113145SjA00 == EnumC113145Sj.A0I) {
                                return null;
                            }
                            return new C131036Em(this.A00.A00(interfaceC165077nI, this.A01, i), enumC113145SjA00);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    final InterfaceC163117jv interfaceC163117jv7 = c67h.A0K;
                    C68G c68g22 = new C68G(interfaceC163117jv7) { // from class: X.6R6
                        public final InterfaceC163117jv A00;
                        public final InterfaceC21907AcR A01;

                        {
                            C24750yX.A0G(interfaceC163117jv7, 1);
                            this.A00 = interfaceC163117jv7;
                            this.A01 = C5WU.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            String string;
                            C7AK c7akBFf;
                            Object obj = c6dj;
                            C24750yX.A0G(c186328po, 0);
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(interfaceC163177k1, 5);
                            C24750yX.A0G(c6d4, 6);
                            Long lBFk = interfaceC165077nI.BFk(i);
                            if (lBFk == null) {
                                InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
                                if (interfaceC113135SiB8s != null && (c7akBFf = interfaceC113135SiB8s.BFf()) != null) {
                                    String strA0B = c7akBFf.A0B("sticker_pack_id");
                                    String strA0A = c7akBFf.A0A("sticker_id");
                                    if (strA0A == null) {
                                        strA0A = "";
                                    }
                                    return new StickerPackMetadata(c6dj != null ? ((ECS) obj).mResultSet.getNullableBoolean(0, 206) : null, null, null, strA0B, strA0A, null, false);
                                }
                            } else {
                                Integer numBAD = interfaceC165077nI.BAD(i);
                                if (numBAD != null && numBAD.intValue() == 1) {
                                    obj = (C6DJ) this.A00.AWM(interfaceC165077nI, i);
                                    if (obj != null) {
                                    }
                                } else if (c6dj == null) {
                                    return null;
                                }
                                ECS ecs = (ECS) obj;
                                if (ecs.mResultSet.getCount() != 0) {
                                    Long nullableLong = ecs.mResultSet.getNullableLong(0, 157);
                                    if (nullableLong == null || (string = nullableLong.toString()) == null) {
                                        string = "";
                                    }
                                    return new StickerPackMetadata(ecs.mResultSet.getNullableBoolean(0, 206), null, null, string, lBFk.toString(), null, false);
                                }
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    final InterfaceC163117jv interfaceC163117jv8 = c67h.A0G;
                    C68G c68g23 = new C68G(context3, fbUserSession, threadKey, interfaceC163117jv8) { // from class: X.68k
                        public final C273418w A00;
                        public final ThreadKey A01;
                        public final InterfaceC163117jv A02;
                        public final FbUserSession A03;
                        public final InterfaceC21907AcR A04;

                        {
                            C24750yX.A0G(interfaceC163117jv8, 4);
                            this.A03 = fbUserSession;
                            this.A01 = threadKey;
                            this.A02 = interfaceC163117jv8;
                            this.A04 = C1296068l.A00;
                            this.A00 = C273318u.A01(context3, 67097);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A04;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            ImmutableList immutableListM410of;
                            C24750yX.A0G(c186328po, 0);
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(interfaceC163177k1, 5);
                            C24750yX.A0G(c6d4, 6);
                            if (interfaceC165077nI.Akz(i) == 0 || interfaceC165077nI.BcD(i) || interfaceC165077nI.BZy(i)) {
                                return null;
                            }
                            ECS ecs = (ECS) this.A02.AWM(interfaceC165077nI, i);
                            String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
                            C0M4 c0m42 = this.A00.A00;
                            c0m42.get();
                            int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
                            int iA00 = -1;
                            if (iA01 == -1) {
                                c0m42.get();
                                iA00 = C6D5.A00(interfaceC161537hH, strValueOf);
                            }
                            C6D5 c6d5 = (C6D5) c0m42.get();
                            int i2 = c6d4.A01;
                            Integer num = (interfaceC165077nI.BA8(i) == null || c6d5.A0B(interfaceC161537hH, interfaceC21890AcA, iA01, iA00, i2)) ? C0RG.A01 : C0RG.A00;
                            if (ecs == null || ecs.mResultSet.getCount() <= 0) {
                                immutableListM410of = ImmutableList.m410of();
                            } else {
                                boolean zA152 = this.A01.A15();
                                int count = ecs.mResultSet.getCount();
                                if (zA152) {
                                    count--;
                                }
                                C066307b c066307bA09 = AbstractC066207a.A09(0, count);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                Iterator it = c066307bA09.iterator();
                                while (it.hasNext()) {
                                    int iA002 = ((AbstractC09700Me) it).A00();
                                    String string = ecs.mResultSet.getString(iA002, 3);
                                    if (string != null) {
                                        long j = ecs.mResultSet.getLong(iA002, 2);
                                        C113905Vz c113905Vz = new C113905Vz();
                                        String string2 = ecs.mResultSet.getString(iA002, 0);
                                        C24750yX.A0C(string2);
                                        c113905Vz.A08 = string2;
                                        c113905Vz.A02 = string;
                                        ((AbstractC187598s8) c113905Vz).A02 = j;
                                        c113905Vz.A0G = ((C6D5) c0m42.get()).A0B(interfaceC161537hH, interfaceC21890AcA, iA01, iA00, i2);
                                        C6FN c6fn = C6FN.A00;
                                        C24750yX.A0G(num, 0);
                                        c113905Vz.A01(c6fn, new C6FO(num));
                                        builder2.add((Object) new C5W2(c113905Vz));
                                    }
                                }
                                immutableListM410of = builder2.build();
                            }
                            C24750yX.A0C(immutableListM410of);
                            return new C6EC(immutableListM410of, interfaceC165077nI.Awn(i), interfaceC165077nI.Akz(i), interfaceC165077nI.BCz(i), false);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    if (threadKey.A1U()) {
                        c68g23 = null;
                    }
                    C68G c68g24 = new C68G(interfaceC163117jv7) { // from class: X.68m
                        public final InterfaceC163117jv A00;
                        public final InterfaceC21907AcR A01;

                        {
                            C24750yX.A0G(interfaceC163117jv7, 1);
                            this.A00 = interfaceC163117jv7;
                            this.A01 = C1296268n.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            Integer numBAD = interfaceC165077nI.BAD(i);
                            Object obj = c6dj;
                            if (numBAD != null) {
                                obj = c6dj;
                                if (numBAD.intValue() == 1) {
                                    obj = (C6DJ) this.A00.AWM(interfaceC165077nI, i);
                                }
                            }
                            if (obj == null) {
                                return null;
                            }
                            ECS ecs = (ECS) obj;
                            if (ecs.mResultSet.getCount() == 0) {
                                return null;
                            }
                            int iAzB = interfaceC165077nI.AzB(i);
                            String string = ecs.mResultSet.getString(0, 93);
                            if (iAzB == 47 || string == null) {
                                return null;
                            }
                            return new C9IP(string);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C44902LBg c44902LBg = zA0q ? new C44902LBg(fbUserSession) : null;
                    C6R7 c6r7 = C6R7.A00;
                    c67h.A05.A00.get();
                    C68G c68g25 = C1280461i.A00(fbUserSession, threadKey) ? new C68G(fbUserSession, context3) { // from class: X.6R8
                        public final Context A00;
                        public final C273418w A01;
                        public final FbUserSession A02;
                        public final InterfaceC21907AcR A03 = C1297869d.A00;

                        {
                            this.A02 = fbUserSession;
                            this.A00 = context3;
                            this.A01 = C273318u.A01(context3, 67172);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(c6d4, 6);
                            if (!interfaceC165077nI.D7u(i) || interfaceC165077nI.BcD(i) || interfaceC165077nI.BV5(i)) {
                                return null;
                            }
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (C18N.A04(ecs) != 0 && c6dj.AZp(0) == 7 && ecs.mResultSet.getNullableLong(0, 101) != null) {
                                    return null;
                                }
                            }
                            C7M9 c7m9 = new C7M9();
                            Context context5 = this.A00;
                            c7m9.A01 = C18N.A0t(context5, 2132023501);
                            c7m9.A00 = C18N.A0t(context5, 2132023500);
                            ((C6DW) C273418w.A0D(this.A01)).A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, c7m9, i, c6d4.A01);
                            c7m9.A03 = C5W1.A02;
                            return new C186288pk(new C142646ln(c7m9));
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    } : null;
                    final byte b2 = b == true ? 1 : 0;
                    C68G c68g26 = new C68G(context3, fbUserSession, threadKey, b2) { // from class: X.6R9
                        public final Context A00;
                        public final FbUserSession A01;
                        public final C273418w A02;
                        public final ThreadKey A03;
                        public final Integer A04;
                        public final InterfaceC21907AcR A05 = C69H.A00;

                        {
                            this.A01 = fbUserSession;
                            this.A00 = context3;
                            this.A03 = threadKey;
                            this.A04 = b2;
                            this.A02 = C273318u.A01(context3, 67097);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A05;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
                        @Override // p000X.C68G
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws Resources.NotFoundException {
                            Object obj;
                            Resources resources;
                            int iIntValue;
                            int iA00;
                            Integer num;
                            Object obj2;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            ThreadKey threadKey2 = this.A03;
                            if ((!threadKey2.A1S() && !threadKey2.A16()) || c6dj == 0) {
                                return null;
                            }
                            ECS ecs = (ECS) c6dj;
                            if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                return null;
                            }
                            if (ecs.mResultSet.getNullableInteger(0, 224) == null || !((C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_review_ig_post_collaboration_request") || C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_review_ig_reel_collaboration_request")) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343303852402500L))) {
                                if ((C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_ig_mention_add_to_story") && C18N.A1X(C1CO.A03(), 72340731166988088L)) || (C24750yX.areEqual(AbstractC93734aB.A16(ecs, 0, 42), "xma_ig_tagged_reel_add_to_story") && C18N.A1X(C1CO.A03(), 72342603772732368L))) {
                                    resources = this.A00.getResources();
                                    iIntValue = C01882._name_removed__res_0x7f190071;
                                } else if (C6S8.A00(C6S6.A00.A00(threadKey2, c6dj))) {
                                    resources = this.A00.getResources();
                                    iIntValue = C01882._name_removed__res_0x7f190081;
                                } else if (C24750yX.areEqual(AbstractC93734aB.A16(ecs, 0, 42), "xma_montage_share") || C24750yX.areEqual(AbstractC93734aB.A16(ecs, 0, 42), "xma_ig_mention_add_to_story")) {
                                    Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 219);
                                    Set setA0G = AbstractC061004r.A0G(new C6SD[]{C6SD.A05, C6SD.A03});
                                    if (nullableInteger == null) {
                                        obj = C6SD.A04;
                                    } else {
                                        obj = C6SD.A00.get(nullableInteger);
                                        if (obj == null) {
                                            obj = C6SD.A06;
                                        }
                                    }
                                    if (setA0G.contains(obj)) {
                                        resources = this.A00.getResources();
                                        iIntValue = C01882._name_removed__res_0x7f19015c;
                                    } else {
                                        if (ecs.mResultSet.getNullableInteger(0, 33) != null) {
                                            iA00 = C0CS.A00(this.A00, r0.intValue());
                                        } else {
                                            resources = this.A00.getResources();
                                            iIntValue = C01882._name_removed__res_0x7f19002a;
                                        }
                                    }
                                } else {
                                    Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 37);
                                    if (nullableInteger2 != null && nullableInteger2.intValue() == 2009) {
                                        Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 219);
                                        Set setA0G2 = AbstractC061004r.A0G(new C6SD[]{C6SD.A05, C6SD.A03});
                                        if (nullableInteger3 == null) {
                                            obj2 = C6SD.A04;
                                        } else {
                                            obj2 = C6SD.A00.get(nullableInteger3);
                                            if (obj2 == null) {
                                                obj2 = C6SD.A06;
                                            }
                                        }
                                        if (setA0G2.contains(obj2)) {
                                        }
                                    }
                                    if (!threadKey2.A16() || (num = this.A04) == null) {
                                        return null;
                                    }
                                    long jBCz = interfaceC165077nI.BCz(i);
                                    C273418w.A0G(this.A02);
                                    int iA01 = C6D5.A01(interfaceC21890AcA, String.valueOf(jBCz));
                                    if (iA01 == -1 || !((ECS) interfaceC21890AcA).mResultSet.getBoolean(iA01, 27)) {
                                        return null;
                                    }
                                    resources = this.A00.getResources();
                                    iIntValue = num.intValue();
                                }
                                iA00 = resources.getDimensionPixelSize(iIntValue);
                            } else {
                                iA00 = AbstractC81593qX.A04(C18N.A0F(this.A00), r7.intValue());
                            }
                            return new C186228pe(iA00, 2);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C6RA c6ra = C6RA.A00;
                    C6RC c6rc = C6RC.A00;
                    C6RE c6re = C6RE.A00;
                    if (zA0q || ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325579259206281L)) {
                        final boolean zAc42 = ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325579259206281L);
                        c68g2 = new C68G(context3, fbUserSession, threadKey, zAc42) { // from class: X.96t
                            public final FbUserSession A00;
                            public final C273418w A01;
                            public final ThreadKey A02;
                            public final boolean A03;
                            public final InterfaceC21907AcR A04 = C97Z.A00;

                            {
                                this.A00 = fbUserSession;
                                this.A02 = threadKey;
                                this.A03 = zAc42;
                                this.A01 = C273318u.A01(context3, 67097);
                            }

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A04;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p000X.C68G
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                                C24750yX.A0G(interfaceC21890AcA, 3);
                                if (!this.A03 && (c6dj == 0 || C18N.A04((ECS) c6dj) == 0 || c6dj.AZp(0) != 7)) {
                                    return null;
                                }
                                int iA00 = C5OR.A00(this.A02);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                int iA04 = C18N.A04((ECS) interfaceC21890AcA);
                                for (int i2 = 0; i2 < iA04; i2++) {
                                    builder2.add((Object) ((C6D5) C273418w.A0D(this.A01)).A0A(interfaceC21890AcA, i2, iA00));
                                }
                                return new C9IU(C1C4.A01(builder2), 6);
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                    } else {
                        c68g2 = null;
                    }
                    C21417ALx c21417ALx = null;
                    C21416ALw c21416ALw = null;
                    System.arraycopy(new C68G[]{c133936Qs, c133946Qt, c68g17, c68g18, c133956Qu, c68g19, c133996Qy, c6r0, c6r1, c68g20, c1295068b2, c6r3, c1296668r2, c68g21, c68g22, c68g23, c68g24, c44902LBg, null, null, c6r7, c68g25, c68g26, c6ra, c6rc, c6re, c68g2}, 0, c68gArr2, 0, 27);
                    c67h.A07.A00.get();
                    if (C1281061o.A00(threadKey)) {
                        C273318u.A06(interfaceC76673fl, 148157);
                        c21415ALv = new C21415ALv(c67h.A0J);
                    } else {
                        c21415ALv = null;
                    }
                    C68G c68g27 = ((C113295Tf) c67h.A0B.A00.get()).A00(threadKey) == C0RG.A01 ? new C68G() { // from class: X.68i
                        public final InterfaceC21907AcR A00 = C1295868j.A00;

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A00;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C6DZ c6dz = C6DZ.A00;
                            if (interfaceC165077nI.B5k(i) == null) {
                                return null;
                            }
                            return c6dz;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    } : null;
                    C6RG c6rg = ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(2342166290665328764L) ? C6RG.A00 : null;
                    C6RI c6ri = C6RI.A00;
                    C1297268x c1297268x2 = C1297268x.A00;
                    AnonymousClass691 anonymousClass6912 = AnonymousClass691.A00;
                    C6RJ c6rj = ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72340082627121352L) ? C6RJ.A00 : null;
                    C6RL c6rl = threadKey.A1L() ? C6RL.A00 : null;
                    C68G c68g28 = new C68G() { // from class: X.693
                        public final InterfaceC21907AcR A00 = C5WO.A00;

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A00;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC163177k1, 5);
                            return AbstractC113195Sq.A02(interfaceC163177k1.B8s());
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C6RN c6rn = C6RN.A00;
                    C68G c68g29 = new C68G() { // from class: X.694
                        public final InterfaceC21907AcR A00 = C5WQ.A00;

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A00;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C190878yk c190878ykB2Q;
                            C24750yX.A0G(interfaceC163177k1, 5);
                            InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
                            if (interfaceC113135SiB8s == null || (c190878ykB2Q = interfaceC113135SiB8s.B2Q()) == null) {
                                return null;
                            }
                            return new NoteMetadata(c190878ykB2Q);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C6RP c6rp = C6RP.A00;
                    C21412ALs c21412ALs = threadKey.A18() ? new C21412ALs() : null;
                    C21419ALz c21419ALz = zA1J ? C21419ALz.A00 : null;
                    C28481DbX c28481DbX = zA1J ? C28481DbX.A00 : null;
                    C21414ALu c21414ALu = zA1J ? new C21414ALu(fbUserSession, context3) : null;
                    C21418ALy c21418ALy = zA1J ? C21418ALy.A00 : null;
                    C6RR c6rr = C6RR.A00;
                    C6RT c6rt = C6RT.A00;
                    boolean zA17 = threadKey.A17();
                    if (zA17) {
                        c21417ALx = C21417ALx.A00;
                    }
                    if (zA17) {
                        c21416ALw = C21416ALw.A00;
                    }
                    C68G c68g30 = new C68G(context3) { // from class: X.69G
                        public final Context A00;
                        public final InterfaceC21907AcR A01 = C69H.A00;

                        {
                            this.A00 = context3;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            if (c6dj == 0) {
                                return null;
                            }
                            ECS ecs = (ECS) c6dj;
                            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && C24750yX.areEqual(ecs.mResultSet.getString(0, 45), "XMA_OPEN_NATIVE")) {
                                return AbstractC93764aE.A0G(this.A00);
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    C69I c69i2 = C69I.A00;
                    if (!((C69K) c67h.A0C.A00.get()).A00(fbUserSession)) {
                        c69i2 = null;
                    }
                    System.arraycopy(new C68G[]{c21415ALv, c68g27, c6rg, c6ri, c1297268x2, anonymousClass6912, c6rj, c6rl, c68g28, c6rn, c68g29, c6rp, c21412ALs, c21419ALz, c28481DbX, c21414ALu, c21418ALy, c6rr, c6rt, c21417ALx, c21416ALw, c68g30, c69i2, new C68G(fbUserSession) { // from class: X.6RV
                        public final FbUserSession A00;
                        public final InterfaceC21907AcR A01 = C68X.A00;

                        {
                            this.A00 = fbUserSession;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
                        /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
                        @Override // p000X.C68G
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
                            C9DQ c9dqA0E;
                            C9DC c9dcA0D;
                            C139056fG c139056fGAgD;
                            C139066fH c139066fHA0E;
                            InterfaceC165277nf interfaceC165277nfA0H;
                            C9DZ c9dzAAJ;
                            if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0) {
                                return null;
                            }
                            boolean z3 = false;
                            if (c6dj.AZp(0) != 7) {
                                return null;
                            }
                            InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                            if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (interfaceC165277nfA0H = c139066fHA0E.A0H()) != null && (c9dzAAJ = interfaceC165277nfA0H.AAJ()) != null) {
                                ImmutableList immutableListA07 = c9dzAAJ.A07("sections", C7G8.class);
                                c9dqA0E = c9dzAAJ.A0E();
                                c9dcA0D = c9dzAAJ.A0D();
                                if (!(immutableListA07 instanceof Collection) || !immutableListA07.isEmpty()) {
                                    Iterator<E> it = immutableListA07.iterator();
                                    while (it.hasNext()) {
                                        C7G5 c7g5 = (C7G5) C1519278x.A00(it);
                                        String strA0B = AbstractC93754aD.A01(c7g5) != 549834224 ? null : new C153627Gb(c7g5.A00).A0B("text");
                                        if (strA0B != null) {
                                            boolean z4 = strA0B.length() == 0;
                                            if (AbstractC93744aC.A01(c7g5) == -1868496628) {
                                                boolean z5 = new C153517Fq(c7g5.A00).A0B("latex_expression").length() == 0;
                                                if (AbstractC93744aC.A01(c7g5) == -623294970) {
                                                    boolean z6 = new C153587Fx(c7g5.A00).A07("code_blocks", C153577Fw.class).isEmpty();
                                                    if (AbstractC93744aC.A01(c7g5) == -991897443) {
                                                        boolean z7 = new C7GA(c7g5.A00).A07("rows", C9DU.class).isEmpty();
                                                        if (!z4 || !z5 || z6 || z7) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!C18N.A1X(C1CO.A08(), 36325351627249963L) || C18N.A1X(C1CO.A08(), 36325351627184426L) || (c9dqA0E == null && z3)) {
                                    return C139856gb.A00;
                                }
                                return null;
                            }
                            c9dqA0E = null;
                            c9dcA0D = null;
                            String strA01 = C6SF.A00.A01(c9dcA0D);
                            if (strA01 != null && strA01.length() != 0) {
                                z3 = true;
                            }
                            if (C18N.A1X(C1CO.A08(), 36325351627249963L)) {
                            }
                            return C139856gb.A00;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    }}, 0, c68gArr2, 27, 24);
                    collectionA1F = AbstractC061004r.A0C(c68gArr2);
                } else if (threadKey.A16()) {
                    final InterfaceC163117jv interfaceC163117jv9 = c67h.A0E;
                    C68G c68g31 = new C68G(fbUserSession, threadKey, interfaceC163117jv9) { // from class: X.68T
                        public final ThreadKey A00;
                        public final InterfaceC163117jv A01;
                        public final C0K4 A02;
                        public final FbUserSession A03;
                        public final InterfaceC21907AcR A04;

                        {
                            C24750yX.A0G(interfaceC163117jv9, 3);
                            this.A03 = fbUserSession;
                            this.A00 = threadKey;
                            this.A01 = interfaceC163117jv9;
                            this.A04 = C68U.A00;
                            this.A02 = AnonymousClass016.A01(C68V.A00);
                        }

                        private final C130906Du A00(String str, String str2, String str3) {
                            return new C130906Du((str2 == null || str2.length() == 0) ? null : AbstractC93754aD.A0H(str2, this.A02), (str3 == null || str3.length() == 0) ? null : AbstractC93754aD.A0H(str3, this.A02), null, null, null, str);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A04;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r30v0, types: [X.6DJ] */
                        /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
                        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
                        /* JADX WARN: Type inference failed for: r6v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
                            Integer nullableInteger;
                            Integer nullableInteger2;
                            String string;
                            C139886ge c139886ge;
                            List listA0j;
                            String string2;
                            String string3;
                            String string4;
                            ?? A1R;
                            String strA0A;
                            C7AH c7ahA0D;
                            AbstractC187648sH abstractC187648sHA02;
                            C7A7 c7a7;
                            C7AH c7ahA0D2;
                            C7AH c7ahA0D3;
                            C7AJ c7ajA0D;
                            C7A7 c7a7A0D;
                            C7A7 c7a7A0D2;
                            String strA0A2;
                            C7A7 c7a7A0D3;
                            String strA0A3;
                            C139056fG c139056fGAgD;
                            C7GM c7gmA0D;
                            C24750yX.A0G(interfaceC165077nI, 1);
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (((nullableInteger = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger.intValue() == 1) || ((nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger2.intValue() == 10))) {
                                    if (this.A00.A15()) {
                                        int i2 = 0;
                                        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                                        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c7gmA0D = c139056fGAgD.A0D()) == null) {
                                            A1R = C17700kr.A00;
                                        } else {
                                            ImmutableList immutableListA07 = c7gmA0D.A07("list", C7GL.class);
                                            A1R = AnonymousClass177.A1R(immutableListA07);
                                            Iterator it = immutableListA07.iterator();
                                            while (it.hasNext()) {
                                                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) it.next();
                                                A1R.add(abstractC187648sH != null ? new C139066fH(abstractC187648sH.A00) : null);
                                            }
                                        }
                                        if (A1R.isEmpty()) {
                                            return null;
                                        }
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 37);
                                        Integer num = (nullableInteger3 == null || nullableInteger3.intValue() != 3009) ? C0RG.A01 : C0RG.A00;
                                        for (C139066fH c139066fH : A1R) {
                                            int i3 = i2 + 1;
                                            C139886ge c139886ge2 = null;
                                            if (c139066fH != null && (c7ahA0D3 = c139066fH.A0D()) != null && (c7ajA0D = c7ahA0D3.A0D()) != null && ((((c7a7A0D = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D.A0A("url")) != null) || ((c7a7A0D2 = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D2.A0A("url_fallback")) != null)) && (c7a7A0D3 = c7ajA0D.A0D()) != null && (strA0A3 = c7a7A0D3.A0A("mime_type")) != null)) {
                                                JSONObject jSONObject = c7ajA0D.A00;
                                                int iOptInt = jSONObject.optInt(Property.ICON_TEXT_FIT_WIDTH);
                                                int iOptInt2 = jSONObject.optInt(Property.ICON_TEXT_FIT_HEIGHT);
                                                if (strA0A3.startsWith("image/")) {
                                                    C130776Dg c130776Dg = new C130776Dg();
                                                    c130776Dg.A0F = strA0A3;
                                                    c130776Dg.A02 = iOptInt;
                                                    c130776Dg.A01 = iOptInt2;
                                                    c130776Dg.A0G = strA0A2;
                                                    c139886ge2 = new C139886ge(new Photo(c130776Dg));
                                                }
                                            }
                                            InterfaceC1519178w interfaceC1519178wA03 = C6S9.A03(c139066fH);
                                            String strA0A4 = (c139066fH == null || (c7ahA0D2 = c139066fH.A0D()) == null) ? null : c7ahA0D2.A0A("title");
                                            if (strA0A4 == null) {
                                                strA0A4 = "";
                                            }
                                            if (c139066fH == null || (c7ahA0D = c139066fH.A0D()) == null || (abstractC187648sHA02 = c7ahA0D.A02(C153527Fr.class, "favicon")) == null || ((strA0A = (c7a7 = new C7A7(abstractC187648sHA02.A00)).A0A("url")) == null && (strA0A = c7a7.A0A("url_fallback")) == null)) {
                                                strA0A = "";
                                            }
                                            arrayListA0t.add(i2, new C194929Hh(interfaceC1519178wA03, c139886ge2, num, strA0A4, "", strA0A, c139886ge2 != null ? c139886ge2.A00.A0G : null, null, C17700kr.A00, i2));
                                            i2 = i3;
                                        }
                                        return new C9IU(arrayListA0t, 11);
                                    }
                                    ECS ecs2 = (ECS) this.A01.AWM(interfaceC165077nI, i);
                                    if (ecs2 == null || C18N.A04(ecs2) == 0) {
                                        return null;
                                    }
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    int iA04 = C18N.A04(ecs2);
                                    for (int i4 = 0; i4 < iA04; i4++) {
                                        String string5 = ecs2.mResultSet.getString(i4, 5);
                                        if ((string5 == null && (string5 = ecs2.mResultSet.getString(i4, 6)) == null) || (string = ecs2.mResultSet.getString(i4, 8)) == null) {
                                            c139886ge = null;
                                        } else {
                                            C130776Dg c130776Dg2 = new C130776Dg();
                                            c130776Dg2.A00(ecs.mResultSet.getString(0, 171));
                                            c130776Dg2.A0F = string;
                                            c130776Dg2.A02 = C18P.A03(ecs.mResultSet.getNullableInteger(0, 33));
                                            Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(0, 34);
                                            c130776Dg2.A01 = nullableInteger4 != null ? nullableInteger4.intValue() : 0;
                                            c130776Dg2.A0G = string5;
                                            c139886ge = new C139886ge(new Photo(c130776Dg2));
                                        }
                                        String string6 = ecs2.mResultSet.getString(i4, 39);
                                        C130906Du c130906DuA00 = string6 != null ? A00(string6, ecs2.mResultSet.getString(i4, 41), ecs2.mResultSet.getString(i4, 45)) : null;
                                        Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(0, 37);
                                        Integer num2 = (nullableInteger5 == null || nullableInteger5.intValue() != 3009) ? C0RG.A01 : C0RG.A00;
                                        if (c130906DuA00 == null) {
                                            String string7 = ecs2.mResultSet.getString(i4, 20);
                                            C186418px c186418px = null;
                                            if (string7 != null && (string4 = ecs2.mResultSet.getString(i4, 19)) != null) {
                                                c186418px = new C186418px(A00(string7, ecs2.mResultSet.getString(i4, 42), ecs2.mResultSet.getString(i4, 46)), string4);
                                            }
                                            String string8 = ecs2.mResultSet.getString(i4, 24);
                                            C186418px c186418px2 = null;
                                            if (string8 != null && (string3 = ecs2.mResultSet.getString(i4, 23)) != null) {
                                                c186418px2 = new C186418px(A00(string8, ecs2.mResultSet.getString(i4, 43), ecs2.mResultSet.getString(i4, 47)), string3);
                                            }
                                            String string9 = ecs2.mResultSet.getString(i4, 28);
                                            C186418px c186418px3 = null;
                                            if (string9 != null && (string2 = ecs2.mResultSet.getString(i4, 27)) != null) {
                                                c186418px3 = new C186418px(A00(string9, ecs2.mResultSet.getString(i4, 44), ecs2.mResultSet.getString(i4, 48)), string2);
                                            }
                                            listA0j = AbstractC12100Xa.A0j(AbstractC16250gj.A1H(c186418px, c186418px2, c186418px3));
                                        } else {
                                            listA0j = C17700kr.A00;
                                        }
                                        long j = ecs2.mResultSet.getLong(i4, 3);
                                        String string10 = ecs2.mResultSet.getString(i4, 15);
                                        String str = "";
                                        if (string10 == null) {
                                            string10 = "";
                                        }
                                        String string11 = ecs2.mResultSet.getString(i4, 16);
                                        if (string11 == null) {
                                            string11 = "";
                                        }
                                        String string12 = ecs2.mResultSet.getString(i4, 34);
                                        if (string12 != null || (string12 = ecs2.mResultSet.getString(i4, 35)) != null) {
                                            str = string12;
                                        }
                                        arrayListA0t2.add(i4, new C194929Hh(c130906DuA00, c139886ge, num2, string10, string11, str, ecs2.mResultSet.getString(i4, 5), ecs2.mResultSet.getString(i4, 17), listA0j, j));
                                    }
                                    return new C9IU(arrayListA0t2, 11);
                                }
                            }
                            return null;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    };
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339824934718539L)) {
                        final Integer numValueOf = Integer.valueOf(C01882._name_removed__res_0x7f190023);
                        c68g = new C68G(context3, fbUserSession, threadKey, numValueOf) { // from class: X.6R9
                            public final Context A00;
                            public final FbUserSession A01;
                            public final C273418w A02;
                            public final ThreadKey A03;
                            public final Integer A04;
                            public final InterfaceC21907AcR A05 = C69H.A00;

                            {
                                this.A01 = fbUserSession;
                                this.A00 = context3;
                                this.A03 = threadKey;
                                this.A04 = numValueOf;
                                this.A02 = C273318u.A01(context3, 67097);
                            }

                            @Override // p000X.C68G
                            public InterfaceC21907AcR Auz() {
                                return this.A05;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
                            @Override // p000X.C68G
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws Resources.NotFoundException {
                                Object obj;
                                Resources resources;
                                int iIntValue;
                                int iA00;
                                Integer num;
                                Object obj2;
                                C24750yX.A0G(interfaceC165077nI, 1);
                                C24750yX.A0G(interfaceC21890AcA, 3);
                                ThreadKey threadKey2 = this.A03;
                                if ((!threadKey2.A1S() && !threadKey2.A16()) || c6dj == 0) {
                                    return null;
                                }
                                ECS ecs = (ECS) c6dj;
                                if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                    return null;
                                }
                                if (ecs.mResultSet.getNullableInteger(0, 224) == null || !((C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_review_ig_post_collaboration_request") || C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_review_ig_reel_collaboration_request")) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343303852402500L))) {
                                    if ((C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_ig_mention_add_to_story") && C18N.A1X(C1CO.A03(), 72340731166988088L)) || (C24750yX.areEqual(AbstractC93734aB.A16(ecs, 0, 42), "xma_ig_tagged_reel_add_to_story") && C18N.A1X(C1CO.A03(), 72342603772732368L))) {
                                        resources = this.A00.getResources();
                                        iIntValue = C01882._name_removed__res_0x7f190071;
                                    } else if (C6S8.A00(C6S6.A00.A00(threadKey2, c6dj))) {
                                        resources = this.A00.getResources();
                                        iIntValue = C01882._name_removed__res_0x7f190081;
                                    } else if (C24750yX.areEqual(AbstractC93734aB.A16(ecs, 0, 42), "xma_montage_share") || C24750yX.areEqual(AbstractC93734aB.A16(ecs, 0, 42), "xma_ig_mention_add_to_story")) {
                                        Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 219);
                                        Set setA0G = AbstractC061004r.A0G(new C6SD[]{C6SD.A05, C6SD.A03});
                                        if (nullableInteger == null) {
                                            obj = C6SD.A04;
                                        } else {
                                            obj = C6SD.A00.get(nullableInteger);
                                            if (obj == null) {
                                                obj = C6SD.A06;
                                            }
                                        }
                                        if (setA0G.contains(obj)) {
                                            resources = this.A00.getResources();
                                            iIntValue = C01882._name_removed__res_0x7f19015c;
                                        } else {
                                            if (ecs.mResultSet.getNullableInteger(0, 33) != null) {
                                                iA00 = C0CS.A00(this.A00, r0.intValue());
                                            } else {
                                                resources = this.A00.getResources();
                                                iIntValue = C01882._name_removed__res_0x7f19002a;
                                            }
                                        }
                                    } else {
                                        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 37);
                                        if (nullableInteger2 != null && nullableInteger2.intValue() == 2009) {
                                            Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 219);
                                            Set setA0G2 = AbstractC061004r.A0G(new C6SD[]{C6SD.A05, C6SD.A03});
                                            if (nullableInteger3 == null) {
                                                obj2 = C6SD.A04;
                                            } else {
                                                obj2 = C6SD.A00.get(nullableInteger3);
                                                if (obj2 == null) {
                                                    obj2 = C6SD.A06;
                                                }
                                            }
                                            if (setA0G2.contains(obj2)) {
                                            }
                                        }
                                        if (!threadKey2.A16() || (num = this.A04) == null) {
                                            return null;
                                        }
                                        long jBCz = interfaceC165077nI.BCz(i);
                                        C273418w.A0G(this.A02);
                                        int iA01 = C6D5.A01(interfaceC21890AcA, String.valueOf(jBCz));
                                        if (iA01 == -1 || !((ECS) interfaceC21890AcA).mResultSet.getBoolean(iA01, 27)) {
                                            return null;
                                        }
                                        resources = this.A00.getResources();
                                        iIntValue = num.intValue();
                                    }
                                    iA00 = resources.getDimensionPixelSize(iIntValue);
                                } else {
                                    iA00 = AbstractC81593qX.A04(C18N.A0F(this.A00), r7.intValue());
                                }
                                return new C186228pe(iA00, 2);
                            }

                            @Override // p000X.C68G
                            public Integer BAX() {
                                return null;
                            }
                        };
                    } else {
                        c68g = null;
                    }
                    C1295068b c1295068b3 = C1295068b.A00;
                    C6R3 c6r32 = C6R3.A00;
                    final C1295468f c1295468f3 = new C1295468f(c67h.A0F);
                    final C6R4 c6r42 = C6R4.A00;
                    collectionA1F = AbstractC061004r.A0C(new C68G[]{c68g31, c68g, c1295068b3, c6r32, new C68G(fbUserSession, c1295468f3, c6r42) { // from class: X.6R5
                        public final C1295468f A00;
                        public final InterfaceC164397m6 A01;
                        public final FbUserSession A02;
                        public final InterfaceC21907AcR A03;

                        {
                            C24750yX.A0G(c6r42, 3);
                            this.A02 = fbUserSession;
                            this.A00 = c1295468f3;
                            this.A01 = c6r42;
                            this.A03 = C5WK.A00;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            EnumC113145Sj enumC113145SjA00 = EnumC113145Sj.A00.A00(interfaceC165077nI.B6m(i));
                            if (enumC113145SjA00 == EnumC113145Sj.A0J || enumC113145SjA00 == EnumC113145Sj.A0I) {
                                return null;
                            }
                            return new C131036Em(this.A00.A00(interfaceC165077nI, this.A01, i), enumC113145SjA00);
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    }, ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(2342166290665328764L) ? C6RG.A00 : null, new C68G(fbUserSession) { // from class: X.6RV
                        public final FbUserSession A00;
                        public final InterfaceC21907AcR A01 = C68X.A00;

                        {
                            this.A00 = fbUserSession;
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
                        /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
                        @Override // p000X.C68G
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
                            C9DQ c9dqA0E;
                            C9DC c9dcA0D;
                            C139056fG c139056fGAgD;
                            C139066fH c139066fHA0E;
                            InterfaceC165277nf interfaceC165277nfA0H;
                            C9DZ c9dzAAJ;
                            if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0) {
                                return null;
                            }
                            boolean z3 = false;
                            if (c6dj.AZp(0) != 7) {
                                return null;
                            }
                            InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                            if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (interfaceC165277nfA0H = c139066fHA0E.A0H()) != null && (c9dzAAJ = interfaceC165277nfA0H.AAJ()) != null) {
                                ImmutableList immutableListA07 = c9dzAAJ.A07("sections", C7G8.class);
                                c9dqA0E = c9dzAAJ.A0E();
                                c9dcA0D = c9dzAAJ.A0D();
                                if (!(immutableListA07 instanceof Collection) || !immutableListA07.isEmpty()) {
                                    Iterator<E> it = immutableListA07.iterator();
                                    while (it.hasNext()) {
                                        C7G5 c7g5 = (C7G5) C1519278x.A00(it);
                                        String strA0B = AbstractC93754aD.A01(c7g5) != 549834224 ? null : new C153627Gb(c7g5.A00).A0B("text");
                                        if (strA0B != null) {
                                            boolean z4 = strA0B.length() == 0;
                                            if (AbstractC93744aC.A01(c7g5) == -1868496628) {
                                                boolean z5 = new C153517Fq(c7g5.A00).A0B("latex_expression").length() == 0;
                                                if (AbstractC93744aC.A01(c7g5) == -623294970) {
                                                    boolean z6 = new C153587Fx(c7g5.A00).A07("code_blocks", C153577Fw.class).isEmpty();
                                                    if (AbstractC93744aC.A01(c7g5) == -991897443) {
                                                        boolean z7 = new C7GA(c7g5.A00).A07("rows", C9DU.class).isEmpty();
                                                        if (!z4 || !z5 || z6 || z7) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!C18N.A1X(C1CO.A08(), 36325351627249963L) || C18N.A1X(C1CO.A08(), 36325351627184426L) || (c9dqA0E == null && z3)) {
                                    return C139856gb.A00;
                                }
                                return null;
                            }
                            c9dqA0E = null;
                            c9dcA0D = null;
                            String strA01 = C6SF.A00.A01(c9dcA0D);
                            if (strA01 != null && strA01.length() != 0) {
                                z3 = true;
                            }
                            if (C18N.A1X(C1CO.A08(), 36325351627249963L)) {
                            }
                            return C139856gb.A00;
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    }, C6RP.A00, C28480DbW.A00});
                } else if (threadKey.A1N()) {
                    c67h.A05.A00.get();
                    collectionA1F = AbstractC16250gj.A1F(C1280461i.A00(fbUserSession, threadKey) ? new C68G(fbUserSession, context3) { // from class: X.6R8
                        public final Context A00;
                        public final C273418w A01;
                        public final FbUserSession A02;
                        public final InterfaceC21907AcR A03 = C1297869d.A00;

                        {
                            this.A02 = fbUserSession;
                            this.A00 = context3;
                            this.A01 = C273318u.A01(context3, 67172);
                        }

                        @Override // p000X.C68G
                        public InterfaceC21907AcR Auz() {
                            return this.A03;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.C68G
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                            C24750yX.A0G(interfaceC165077nI, 1);
                            C24750yX.A0G(interfaceC21890AcA, 3);
                            C24750yX.A0G(interfaceC161537hH, 4);
                            C24750yX.A0G(c6d4, 6);
                            if (!interfaceC165077nI.D7u(i) || interfaceC165077nI.BcD(i) || interfaceC165077nI.BV5(i)) {
                                return null;
                            }
                            if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (C18N.A04(ecs) != 0 && c6dj.AZp(0) == 7 && ecs.mResultSet.getNullableLong(0, 101) != null) {
                                    return null;
                                }
                            }
                            C7M9 c7m9 = new C7M9();
                            Context context5 = this.A00;
                            c7m9.A01 = C18N.A0t(context5, 2132023501);
                            c7m9.A00 = C18N.A0t(context5, 2132023500);
                            ((C6DW) C273418w.A0D(this.A01)).A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, c7m9, i, c6d4.A01);
                            c7m9.A03 = C5W1.A02;
                            return new C186288pk(new C142646ln(c7m9));
                        }

                        @Override // p000X.C68G
                        public Integer BAX() {
                            return null;
                        }
                    } : null);
                } else {
                    collectionA1F = C17700kr.A00;
                }
                C68G[] c68gArr3 = new C68G[36];
                C69L c69l = C69L.A00;
                C273318u.A06(interfaceC76673fl, 148158);
                final InterfaceC163117jv interfaceC163117jv10 = c67h.A0I;
                C68G c68g32 = new C68G(context3, fbUserSession, threadKey, interfaceC163117jv10) { // from class: X.69O
                    public final Context A00;
                    public final FbUserSession A01;
                    public final C273418w A02;
                    public final InterfaceC163117jv A03;
                    public final ThreadKey A04;
                    public final InterfaceC21907AcR A05;

                    {
                        C24750yX.A0G(interfaceC163117jv10, 4);
                        this.A04 = threadKey;
                        this.A00 = context3;
                        this.A01 = fbUserSession;
                        this.A03 = interfaceC163117jv10;
                        this.A05 = C69P.A00;
                        this.A02 = C273518x.A00(284);
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A05;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x009a  */
                    @Override // p000X.C68G
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        Reactor reactor;
                        Object next;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(interfaceC161537hH, 4);
                        C24750yX.A0G(interfaceC163177k1, 5);
                        C24750yX.A0G(c6d4, 6);
                        ECS ecs = (ECS) this.A03.AWM(interfaceC165077nI, i);
                        if (ecs == null || ecs.mResultSet.getCount() <= 0) {
                            return null;
                        }
                        C131236Fl c131236Fl = new C131236Fl();
                        int count = ecs.mResultSet.getCount();
                        boolean z3 = false;
                        Long nullableLong = null;
                        for (int i2 = 0; i2 < count; i2++) {
                            String string = ecs.mResultSet.getString(i2, 3);
                            C24750yX.A0F(string);
                            if (string.length() > 0) {
                                int integer = ecs.mResultSet.getInteger(i2, 4);
                                String strValueOf = String.valueOf(ecs.mResultSet.getLong(i2, 0));
                                if (!ecs.mResultSet.getBoolean(i2, 11)) {
                                    FbUserSession fbUserSession2 = this.A01;
                                    if (!C24750yX.areEqual(strValueOf, ((FbUserSessionImpl) fbUserSession2).A02)) {
                                        C273318u.A05(this.A00, 66200);
                                        String str = C1CL.A02(fbUserSession2).mUserId;
                                        C24750yX.A0C(str);
                                        boolean z4 = C24750yX.areEqual(strValueOf, str);
                                        Integer[] numArrA00 = C0RG.A00(4);
                                        Reaction reaction = new Reaction(string, (integer < 0 || integer >= numArrA00.length) ? C0RG.A00 : numArrA00[integer]);
                                        String string2 = ecs.mResultSet.getString(i2, 7);
                                        if (string2 == null) {
                                            string2 = "";
                                        }
                                        String strA04 = ((C0C9) this.A02.A00.get()).A04(ecs.mResultSet.getNullableLong(i2, 10), ecs.mResultSet.getString(i2, 8), ecs.mResultSet.getString(i2, 9), false);
                                        c131236Fl.A02(reaction, new Reactor(string2, strValueOf, strA04 != null ? strA04 : "", z4));
                                        if (z4) {
                                            nullableLong = ecs.mResultSet.getNullableLong(i2, 12);
                                            z3 = true;
                                        }
                                    }
                                }
                            }
                        }
                        ImmutableMultimap immutableMultimapA00 = c131236Fl.A00();
                        C24750yX.A0F(immutableMultimapA00);
                        C24750yX.A0G(immutableMultimapA00, 0);
                        ImmutableCollection immutableCollectionAS3 = immutableMultimapA00.AS3();
                        C24750yX.A0C(immutableCollectionAS3);
                        Map.Entry entry = (Map.Entry) AbstractC12100Xa.A0O(immutableCollectionAS3);
                        if (entry != null && (reactor = (Reactor) entry.getValue()) != null && !reactor.A03) {
                            ImmutableCollection immutableCollectionAS32 = immutableMultimapA00.AS3();
                            C24750yX.A0C(immutableCollectionAS32);
                            Iterator<E> it = immutableCollectionAS32.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                Map.Entry entry2 = (Map.Entry) next;
                                if (entry2 == null) {
                                    C24750yX.A0F(entry2);
                                }
                                if (((Reactor) entry2.getValue()).A03) {
                                    break;
                                }
                            }
                            Map.Entry entry3 = (Map.Entry) next;
                            if (entry3 != null) {
                                C131236Fl c131236Fl2 = new C131236Fl();
                                c131236Fl2.A02(entry3.getKey(), entry3.getValue());
                                ImmutableCollection<Map.Entry> immutableCollectionAS33 = immutableMultimapA00.AS3();
                                C24750yX.A0C(immutableCollectionAS33);
                                for (Map.Entry entry4 : immutableCollectionAS33) {
                                    if (entry4 == null) {
                                        C24750yX.A0F(entry4);
                                    }
                                    Object key = entry4.getKey();
                                    Reactor reactor2 = (Reactor) entry4.getValue();
                                    if (!reactor2.A03) {
                                        c131236Fl2.A02(key, reactor2);
                                    }
                                }
                                immutableMultimapA00 = c131236Fl2.A00();
                                C24750yX.A0C(immutableMultimapA00);
                            }
                        }
                        return new C6EP(immutableMultimapA00, nullableLong, z3);
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return 18;
                    }
                };
                final boolean zA16 = threadKey.A16();
                final C69Q c69q = new C69Q(fbUserSession, context3);
                final InterfaceC163117jv interfaceC163117jv11 = c67h.A0K;
                if (zA15) {
                    listA0C = C17700kr.A00;
                } else {
                    final List listA0C3 = AbstractC061004r.A0C(new InterfaceC163187k2[]{C69R.A00, new C69S(fbUserSession)});
                    listA0C = AbstractC061004r.A0C(new InterfaceC164027lS[]{new InterfaceC164027lS(fbUserSession, listA0C3) { // from class: X.69T
                        public final List A00;
                        public final FbUserSession A01;
                        public final InterfaceC21907AcR A02 = C69U.A00;

                        {
                            this.A01 = fbUserSession;
                            this.A00 = listA0C3;
                        }

                        @Override // p000X.InterfaceC164027lS
                        public InterfaceC21907AcR Auz() {
                            return this.A02;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.InterfaceC164027lS
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0C(C6DJ c6dj) {
                            if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                return null;
                            }
                            Object objBPU = c6dj.BPU();
                            if ((objBPU != null ? ((AbstractC187648sH) objBPU).A09("layout_type", EnumC138776ej.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null) == EnumC138776ej.SINGLE) {
                                return C6SH.A00.A00(c6dj, "TamReplyXmaCustomTemplateMetadataAdder", this.A00, true);
                            }
                            return null;
                        }
                    }, new InterfaceC164027lS(fbUserSession) { // from class: X.69V
                        public final FbUserSession A00;
                        public final InterfaceC21907AcR A01 = AnonymousClass690.A00;

                        {
                            this.A00 = fbUserSession;
                        }

                        @Override // p000X.InterfaceC164027lS
                        public InterfaceC21907AcR Auz() {
                            return this.A01;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.InterfaceC164027lS
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0C(C6DJ c6dj) {
                            if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                                return null;
                            }
                            return C138786ek.A00.A01(c6dj);
                        }
                    }, new InterfaceC164027lS() { // from class: X.69W
                        public final InterfaceC21907AcR A00 = C69X.A00;

                        @Override // p000X.InterfaceC164027lS
                        public InterfaceC21907AcR Auz() {
                            return this.A00;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.InterfaceC164027lS
                        public /* bridge */ /* synthetic */ InterfaceC118405he B0C(C6DJ c6dj) {
                            String string;
                            if (c6dj == 0) {
                                return null;
                            }
                            ECS ecs = (ECS) c6dj;
                            if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (string = ecs.mResultSet.getString(0, 42)) == null || !string.equals("xma_open_quicksnap")) {
                                return null;
                            }
                            return new C9IO(c6dj.AjB(), 5);
                        }
                    }});
                }
                InterfaceC163167k0[] interfaceC163167k0ArrA032 = C67H.A03(fbUserSession, threadKey, c67h);
                final InterfaceC163167k0[] interfaceC163167k0Arr2 = (InterfaceC163167k0[]) Arrays.copyOf(interfaceC163167k0ArrA032, interfaceC163167k0ArrA032.length);
                C68G c68g33 = new C68G(context3, fbUserSession, interfaceC163117jv11, c69q, listA0C, interfaceC163167k0Arr2, zA16) { // from class: X.69Y
                    public final Context A00;
                    public final InterfaceC163117jv A01;
                    public final C69Z A02;
                    public final C1297769c A03;
                    public final C1297569a A04;
                    public final C1297969e A05;
                    public final List A06;
                    public final List A07;
                    public final boolean A08;
                    public final FbUserSession A09;
                    public final InterfaceC21907AcR A0A;

                    {
                        C24750yX.A0G(interfaceC163117jv11, 5);
                        C24750yX.A0G(interfaceC163167k0Arr2, 7);
                        this.A09 = fbUserSession;
                        this.A00 = context3;
                        this.A08 = zA16;
                        this.A01 = interfaceC163117jv11;
                        this.A07 = listA0C;
                        this.A06 = AbstractC16250gj.A1H(Arrays.copyOf(interfaceC163167k0Arr2, interfaceC163167k0Arr2.length));
                        this.A02 = new C69Z(context3);
                        C1297569a c1297569a = new C1297569a(c69q);
                        this.A04 = c1297569a;
                        this.A03 = new C1297769c(context3, c1297569a);
                        this.A05 = C1297969e.A00;
                        this.A0A = C1298169g.A00;
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A0A;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
                    @Override // p000X.C68G
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        Iterator it;
                        Long lB9w;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(interfaceC161537hH, 4);
                        C24750yX.A0G(interfaceC163177k1, 5);
                        C24750yX.A0G(c6d4, 6);
                        Integer numBAD = interfaceC165077nI.BAD(i);
                        if (numBAD == null || numBAD.intValue() != 1) {
                            String strBA6 = interfaceC165077nI.BA6(i);
                            if (strBA6 == null) {
                                String name = interfaceC165077nI.getName(i);
                                if (!this.A08 || name == null || name.length() == 0 || (strBA6 = C18O.A0f(this.A00, name, 2132032884)) == null) {
                                    return null;
                                }
                                if (interfaceC165077nI.BA8(i) != null && interfaceC165077nI.BAB(i) != null) {
                                    C6DJ c6dj2 = (C6DJ) this.A01.AWM(interfaceC165077nI, i);
                                    it = this.A06.iterator();
                                    while (it.hasNext()) {
                                        AbstractC187598s8 abstractC187598s8A4n = ((InterfaceC163167k0) it.next()).A4n(c186328po, c6dj2, interfaceC165077nI, c6d4, i);
                                        if (abstractC187598s8A4n != null) {
                                            C1297769c c1297769c = this.A03;
                                            C186288pk c186288pkB0E = c1297769c.B0E(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, i);
                                            Integer numBAA = interfaceC165077nI.BAA(i);
                                            C9IK c9ik = null;
                                            if (numBAA != null && numBAA.intValue() == 16 && (lB9w = interfaceC165077nI.B9w(i)) != null) {
                                                c9ik = new C9IK(lB9w.longValue(), 1);
                                            }
                                            this.A02.A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, abstractC187598s8A4n, i, c6d4.A01);
                                            C1297569a c1297569a = this.A04;
                                            abstractC187598s8A4n.A01(c1297569a.A00, c1297569a.A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, i));
                                            abstractC187598s8A4n.A01(C6A9.A01, C6A9.A00(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, i));
                                            if (c186288pkB0E != null) {
                                                abstractC187598s8A4n.A01(c1297769c.A00, c186288pkB0E);
                                            }
                                            if (c9ik != null) {
                                                abstractC187598s8A4n.A01(C1297969e.A01, c9ik);
                                            }
                                            for (InterfaceC164027lS interfaceC164027lS : this.A07) {
                                                InterfaceC118405he interfaceC118405heB0C = interfaceC164027lS.B0C(c6dj2);
                                                if (interfaceC118405heB0C != null) {
                                                    abstractC187598s8A4n.A01(interfaceC164027lS.Auz(), interfaceC118405heB0C);
                                                }
                                            }
                                            return new C186408pw(abstractC187598s8A4n.A00(), strBA6);
                                        }
                                    }
                                }
                            } else if (interfaceC165077nI.BA8(i) != null) {
                                C6DJ c6dj22 = (C6DJ) this.A01.AWM(interfaceC165077nI, i);
                                it = this.A06.iterator();
                                while (it.hasNext()) {
                                }
                            }
                        }
                        return null;
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C1298269h c1298269h = C1298269h.A00;
                C1298469j c1298469j = C1298469j.A00;
                final InterfaceC164387m5 interfaceC164387m5 = !zA15 ? new InterfaceC164387m5(fbUserSession, context3) { // from class: X.69l
                    public final C273418w A00;
                    public final FbUserSession A01;

                    {
                        this.A01 = fbUserSession;
                        this.A00 = C273318u.A01(context3, 67097);
                    }

                    @Override // p000X.InterfaceC164387m5
                    public EnumC134246Ry Ayu(String str) {
                        C24750yX.A0G(str, 0);
                        Integer numA0e = AbstractC18180ln.A0e(str);
                        if (numA0e == null) {
                            return null;
                        }
                        int iIntValue = numA0e.intValue();
                        if (iIntValue == 0) {
                            return EnumC134246Ry.A07;
                        }
                        if (iIntValue == 1) {
                            return EnumC134246Ry.A09;
                        }
                        if (iIntValue == 2) {
                            return EnumC134246Ry.A08;
                        }
                        if (iIntValue == 3) {
                            return EnumC134246Ry.A0A;
                        }
                        if (iIntValue == 4) {
                            return EnumC134246Ry.A03;
                        }
                        if (iIntValue == 5) {
                            return EnumC134246Ry.A04;
                        }
                        return null;
                    }

                    @Override // p000X.InterfaceC164387m5
                    public int BD0(InterfaceC161537hH interfaceC161537hH, String str) throws NumberFormatException {
                        Object next;
                        C24750yX.A0G(str, 0);
                        long j = Long.parseLong(str);
                        C273418w.A0G(this.A00);
                        C02M.A05("ParticipantAdapterUtil.getSenderIndexInNonParticipantListFromContactPK", 1243372067);
                        try {
                            C112355Oc c112355Oc = (C112355Oc) interfaceC161537hH;
                            Iterator it = AbstractC066207a.A09(0, C18N.A04(c112355Oc)).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (j == c112355Oc.mResultSet.getLong(AnonymousClass001.A01(next), 5)) {
                                    break;
                                }
                            }
                            Integer num = (Integer) next;
                            int iIntValue = num != null ? num.intValue() : -1;
                            C02M.A00(1427356539);
                            return iIntValue;
                        } catch (Throwable th) {
                            C02M.A00(2109422289);
                            throw th;
                        }
                    }

                    @Override // p000X.InterfaceC164387m5
                    public int BD1(InterfaceC21890AcA interfaceC21890AcA, String str) throws NumberFormatException {
                        Object next;
                        C24750yX.A0G(str, 0);
                        long j = Long.parseLong(str);
                        C273418w.A0G(this.A00);
                        C02M.A05("ParticipantAdapterUtil.getSenderIndexInParticipantListFromContactPK", 1077040523);
                        try {
                            C112345Ob c112345Ob = (C112345Ob) interfaceC21890AcA;
                            Iterator it = AbstractC066207a.A09(0, C18N.A04(c112345Ob)).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (j == c112345Ob.mResultSet.getLong(AnonymousClass001.A01(next), 26)) {
                                    break;
                                }
                            }
                            Integer num = (Integer) next;
                            int iIntValue = num != null ? num.intValue() : -1;
                            C02M.A00(-2144706726);
                            return iIntValue;
                        } catch (Throwable th) {
                            C02M.A00(908367719);
                            throw th;
                        }
                    }
                } : new InterfaceC164387m5(fbUserSession, context3) { // from class: X.6Rd
                    public final C273418w A00;
                    public final FbUserSession A01;

                    {
                        this.A01 = fbUserSession;
                        this.A00 = C273318u.A01(context3, 67097);
                    }

                    @Override // p000X.InterfaceC164387m5
                    public EnumC134246Ry Ayu(String str) {
                        C24750yX.A0G(str, 0);
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A01))) {
                            return EnumC134246Ry.A07;
                        }
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A0C))) {
                            return EnumC134246Ry.A09;
                        }
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A0N))) {
                            return EnumC134246Ry.A0A;
                        }
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A0Y))) {
                            return EnumC134246Ry.A08;
                        }
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A0j))) {
                            return EnumC134246Ry.A03;
                        }
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A0u))) {
                            return EnumC134246Ry.A04;
                        }
                        if (str.equals(AbstractC133786Qd.A00(C0RG.A1G))) {
                            return EnumC134246Ry.A02;
                        }
                        return null;
                    }

                    @Override // p000X.InterfaceC164387m5
                    public int BD0(InterfaceC161537hH interfaceC161537hH, String str) {
                        C24750yX.A0G(str, 0);
                        C273418w.A0G(this.A00);
                        return C6D5.A00(interfaceC161537hH, str);
                    }

                    @Override // p000X.InterfaceC164387m5
                    public int BD1(InterfaceC21890AcA interfaceC21890AcA, String str) {
                        C24750yX.A0G(str, 0);
                        C273418w.A0G(this.A00);
                        return C6D5.A01(interfaceC21890AcA, str);
                    }
                };
                C68G c68g34 = new C68G(context3, fbUserSession, threadKey, interfaceC164387m5) { // from class: X.69m
                    public final FbUserSession A00;
                    public final C273418w A01;
                    public final ThreadKey A02;
                    public final InterfaceC164387m5 A03;
                    public final InterfaceC21907AcR A04 = C1298869n.A00;

                    {
                        this.A00 = fbUserSession;
                        this.A02 = threadKey;
                        this.A03 = interfaceC164387m5;
                        this.A01 = C273318u.A01(context3, 67097);
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A04;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x012a  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x0159  */
                    @Override // p000X.C68G
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        String strAyt;
                        String strAys;
                        String strAyv;
                        C134256Rz c134256Rz;
                        String strA0A;
                        ECS ecs;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(interfaceC161537hH, 4);
                        C24750yX.A0G(interfaceC163177k1, 5);
                        C24750yX.A0G(c6d4, 6);
                        String strAyr = interfaceC165077nI.Ayr(i);
                        if (strAyr == null || AbstractC18130li.A0Q(strAyr) || (strAyt = interfaceC165077nI.Ayt(i)) == null || AbstractC18130li.A0Q(strAyt) || (strAys = interfaceC165077nI.Ays(i)) == null || AbstractC18130li.A0Q(strAys) || (strAyv = interfaceC165077nI.Ayv(i)) == null || AbstractC18130li.A0Q(strAyv)) {
                            return null;
                        }
                        int i2 = 0;
                        List listA0w = C18O.A0w(strAyt, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        List listA0w2 = C18O.A0w(strAyr, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        List listA0w3 = C18O.A0w(strAys, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        List listA0w4 = C18O.A0w(strAyv, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        if (listA0w.size() != listA0w2.size() || listA0w3.size() != listA0w2.size() || listA0w4.size() != listA0w2.size()) {
                            return null;
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        Iterator it = listA0w2.iterator();
                        while (it.hasNext()) {
                            int i3 = i2 + 1;
                            String strA0h = AnonymousClass001.A0h(it);
                            Integer numA0e = AbstractC18180ln.A0e(AbstractC93744aC.A0r(C18N.A0w(listA0w3, i2)));
                            if (numA0e != null) {
                                int iIntValue = numA0e.intValue();
                                Integer numA0e2 = AbstractC18180ln.A0e(AbstractC93744aC.A0r(C18N.A0w(listA0w, i2)));
                                if (numA0e2 != null) {
                                    int iIntValue2 = numA0e2.intValue();
                                    String strA0r = AbstractC93744aC.A0r(C18N.A0w(listA0w4, i2));
                                    InterfaceC164387m5 interfaceC164387m52 = this.A03;
                                    EnumC134246Ry enumC134246RyAyu = interfaceC164387m52.Ayu(strA0r);
                                    if (enumC134246RyAyu != null) {
                                        if (enumC134246RyAyu == EnumC134246Ry.A07) {
                                            ThreadKey threadKey2 = this.A02;
                                            if (threadKey2.A1S() || threadKey2.A11() || threadKey2.A14()) {
                                                String strA0r2 = AbstractC93744aC.A0r(strA0h);
                                                int iBD1 = interfaceC164387m52.BD1(interfaceC21890AcA, strA0r2);
                                                if (iBD1 == -1) {
                                                    iBD1 = interfaceC164387m52.BD0(interfaceC161537hH, strA0r2);
                                                    if (iBD1 != -1) {
                                                        ecs = (ECS) interfaceC161537hH;
                                                        strA0A = AbstractC93734aB.A16(ecs, iBD1, 1);
                                                        if (strA0A == null) {
                                                            strA0A = "";
                                                        }
                                                    }
                                                } else {
                                                    strA0A = ((C6D5) C273418w.A0D(this.A01)).A0A(interfaceC21890AcA, iBD1, C5OR.A00(threadKey2));
                                                    ecs = (ECS) interfaceC21890AcA;
                                                }
                                                String strA16 = AbstractC93734aB.A16(ecs, iBD1, 0);
                                                c134256Rz = new C134256Rz();
                                                c134256Rz.A04 = strA16;
                                                c134256Rz.A03 = strA0A;
                                                C2N6.A07(strA0A, "displayName");
                                                c134256Rz.A02 = enumC134246RyAyu;
                                                if (!c134256Rz.A05.contains("mentionType")) {
                                                    HashSet hashSetA0y = C18N.A0y(c134256Rz.A05);
                                                    c134256Rz.A05 = hashSetA0y;
                                                    hashSetA0y.add("mentionType");
                                                }
                                                c134256Rz.A00 = iIntValue;
                                                c134256Rz.A01 = iIntValue2;
                                                builderA0x.add((Object) new TextMentionRange(c134256Rz));
                                            } else if (enumC134246RyAyu == EnumC134246Ry.A09 || enumC134246RyAyu == EnumC134246Ry.A08 || enumC134246RyAyu == EnumC134246Ry.A02 || enumC134246RyAyu.A00()) {
                                                c134256Rz = new C134256Rz();
                                                c134256Rz.A02 = enumC134246RyAyu;
                                                if (!c134256Rz.A05.contains("mentionType")) {
                                                }
                                                c134256Rz.A00 = iIntValue;
                                                c134256Rz.A01 = iIntValue2;
                                                builderA0x.add((Object) new TextMentionRange(c134256Rz));
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = i3;
                        }
                        ImmutableList immutableListBuild2 = builderA0x.build();
                        if (immutableListBuild2.isEmpty()) {
                            return null;
                        }
                        ImmutableList.m410of();
                        return new C6S1(immutableListBuild2);
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C1298969o c1298969o = new C1298969o(context3);
                C1299169q c1299169q = C1299169q.A00;
                C68G c68g35 = new C68G(fbUserSession, context3) { // from class: X.69s
                    public final FbUserSession A00;
                    public final C273418w A01;
                    public final InterfaceC21907AcR A02 = C1299469t.A00;

                    {
                        this.A00 = fbUserSession;
                        this.A01 = C273318u.A01(context3, 67097);
                    }

                    public static final PSIQueryPlan A00(C7FP c7fp) {
                        AbstractC187648sH abstractC187648sHA02;
                        if (c7fp == null || (abstractC187648sHA02 = c7fp.A02(C7FO.class, "psi_query_plan")) == null) {
                            return null;
                        }
                        C153417Fg c153417Fg = new C153417Fg(abstractC187648sHA02.A00);
                        List listA04 = c153417Fg.A04("conversations");
                        if (listA04 == null) {
                            listA04 = C17700kr.A00;
                        }
                        List listA042 = c153417Fg.A04("queries");
                        if (listA042 == null) {
                            listA042 = C17700kr.A00;
                        }
                        JSONObject jSONObject = c153417Fg.A00;
                        Long lA0Z = jSONObject.isNull("timeStartMs") ^ true ? AbstractC93744aC.A0Z("timeStartMs", jSONObject) : null;
                        Long lA0Z2 = jSONObject.isNull("timeEndMs") ^ true ? AbstractC93744aC.A0Z("timeEndMs", jSONObject) : null;
                        Integer numA01 = A01("maxRelevant", jSONObject);
                        Integer numA012 = A01("maxRelevantPerQuery", jSONObject);
                        Integer numA013 = A01("minRelevantPerQuery", jSONObject);
                        Double dValueOf = jSONObject.isNull("distanceThreshold") ^ true ? Double.valueOf(jSONObject.optDouble("distanceThreshold")) : null;
                        Integer numA014 = A01("contextWindowAbove", jSONObject);
                        Integer numA015 = A01("contextWindowBelow", jSONObject);
                        Integer numA016 = A01("includeLastNMessages", jSONObject);
                        Integer numA0X = jSONObject.isNull("maxTotal") ^ true ? AbstractC93744aC.A0X("maxTotal", jSONObject) : null;
                        String strA0A = c153417Fg.A0A("queryType");
                        if (strA0A == null) {
                            strA0A = "";
                        }
                        C18P.A1I(listA04, listA042);
                        PSIQueryPlan pSIQueryPlan = new PSIQueryPlan();
                        pSIQueryPlan.A0B = listA04;
                        pSIQueryPlan.A0C = listA042;
                        pSIQueryPlan.A09 = lA0Z;
                        pSIQueryPlan.A08 = lA0Z2;
                        pSIQueryPlan.A04 = numA01;
                        pSIQueryPlan.A05 = numA012;
                        pSIQueryPlan.A07 = numA013;
                        pSIQueryPlan.A00 = dValueOf;
                        pSIQueryPlan.A01 = numA014;
                        pSIQueryPlan.A02 = numA015;
                        pSIQueryPlan.A03 = numA016;
                        pSIQueryPlan.A06 = numA0X;
                        pSIQueryPlan.A0A = strA0A;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return pSIQueryPlan;
                    }

                    public static Integer A01(String str, JSONObject jSONObject) {
                        if (!jSONObject.isNull(str)) {
                            return Integer.valueOf(jSONObject.optInt(str));
                        }
                        return null;
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A02;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x01e2  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x01f3  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x021a A[PHI: r25
                      0x021a: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v6 java.lang.String) binds: [B:81:0x0217, B:72:0x01e0] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x021f A[PHI: r15 r25
                      0x021f: PHI (r15v1 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v4 java.lang.Integer) binds: [B:84:0x021c, B:75:0x01f1] A[DONT_GENERATE, DONT_INLINE]
                      0x021f: PHI (r25v2 java.lang.String) = (r25v1 java.lang.String), (r25v5 java.lang.String) binds: [B:84:0x021c, B:75:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // p000X.C68G
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        String string;
                        ImmutableList immutableListA04;
                        String strA0A;
                        String strA0A2;
                        String strA0A3;
                        String strA0A4;
                        EnumC198319Ym enumC198319Ym;
                        Long lA0Z;
                        EnumC142706lu enumC142706lu;
                        String strA0A5;
                        boolean z3;
                        ArrayList arrayListA1R;
                        String strA0c;
                        Integer numA0X;
                        Integer numA0X2;
                        JSONObject jSONObject;
                        JSONObject jSONObject2;
                        AbstractC187648sH abstractC187648sHA02;
                        ImmutableList immutableListA06;
                        Iterator<E> it;
                        String string2;
                        Object next;
                        Long nullableLong;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(interfaceC161537hH, 4);
                        C24750yX.A0G(interfaceC163177k1, 5);
                        C24750yX.A0G(c6d4, 6);
                        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                        String strA0A6 = null;
                        C7FP c7fpAYP = interfaceC113135SiB8u != null ? interfaceC113135SiB8u.AYP() : null;
                        int iAzp = interfaceC165077nI.Azp(i);
                        Integer num = (Integer.valueOf(iAzp) == null || iAzp == 0 || iAzp != 1) ? C0RG.A00 : C0RG.A01;
                        String strAcG = interfaceC165077nI.AcG(i);
                        if (strAcG == null && c7fpAYP == null && num == C0RG.A00) {
                            return null;
                        }
                        String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
                        C273418w.A0G(this.A01);
                        int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
                        if (iA01 >= 0) {
                            ECS ecs = (ECS) interfaceC21890AcA;
                            string = (iA01 >= C18N.A04(ecs) || (nullableLong = ecs.mResultSet.getNullableLong(iA01, 73)) == null) ? null : nullableLong.toString();
                        } else {
                            string = null;
                        }
                        if (c7fpAYP != null) {
                            immutableListA04 = c7fpAYP.A04("bot_response_additional_message_otids");
                            strA0A = c7fpAYP.A0A("bot_invocation_message_id");
                            strA0A2 = c7fpAYP.A0A("bot_invocation_message_otid");
                            strA0A3 = c7fpAYP.A0A("bot_invocation_logging_id");
                            strA0A4 = c7fpAYP.A0A("bot_invocation_sender_id");
                            enumC198319Ym = (EnumC198319Ym) c7fpAYP.A09("bot_subscription_product_type", EnumC198319Ym.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            lA0Z = AbstractC93744aC.A0Z("bot_subscription_id", c7fpAYP.A00);
                            enumC142706lu = (EnumC142706lu) c7fpAYP.A09(AbstractC165597oP.A00(429), EnumC142706lu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        } else {
                            immutableListA04 = null;
                            strA0A = null;
                            strA0A2 = null;
                            strA0A3 = null;
                            strA0A4 = null;
                            enumC198319Ym = null;
                            lA0Z = null;
                            enumC142706lu = null;
                        }
                        EnumC142716lv enumC142716lv = null;
                        if (c6dj != 0) {
                            ECS ecs2 = (ECS) c6dj;
                            if (C18N.A04(ecs2) != 0 && c6dj.AZp(0) == 7 && C18N.A1X(C1CO.A08(), 36321052375991440L) && (string2 = ecs2.mResultSet.getString(0, 48)) != null) {
                                Iterator<E> it2 = EnumC142716lv.A00.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    if (AbstractC18130li.A0V(string2, ((EnumC142716lv) next).key, true)) {
                                        break;
                                    }
                                }
                                enumC142716lv = (EnumC142716lv) next;
                            }
                        }
                        if (c7fpAYP != null) {
                            strA0A5 = c7fpAYP.A0A("original_prompt_text");
                            if (!c7fpAYP.A00.isNull("is_error")) {
                                z3 = true;
                                if (!c7fpAYP.A0C("is_error")) {
                                }
                            }
                            arrayListA1R = null;
                            if (c7fpAYP != null && (immutableListA06 = c7fpAYP.A06("imagine_media_info", C9DF.class)) != null && !immutableListA06.isEmpty()) {
                                arrayListA1R = AnonymousClass177.A1R(immutableListA06);
                                it = immutableListA06.iterator();
                                while (it.hasNext()) {
                                    JSONObject jSONObjectA11 = AbstractC93744aC.A11(it);
                                    Long lA0Z2 = AbstractC93744aC.A0Z("imagine_media_id", jSONObjectA11);
                                    boolean zOptBoolean = jSONObjectA11.optBoolean("editable", AbstractC93754aD.A1T(jSONObjectA11.optInt("editable"), 1));
                                    boolean zOptBoolean2 = jSONObjectA11.optBoolean("animatable", AbstractC93754aD.A1T(jSONObjectA11.optInt("animatable"), 1));
                                    EnumC198359Yq enumC198359Yq = (EnumC198359Yq) AbstractC93764aE.A0U(EnumC198359Yq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "image_source", jSONObjectA11);
                                    if (enumC198359Yq == null) {
                                        enumC198359Yq = EnumC198359Yq.UNKNOWN;
                                    }
                                    arrayListA1R.add(new AIImagineMediaInfo(enumC198359Yq, lA0Z2, AbstractC93764aE.A0c("response_id", jSONObjectA11), zOptBoolean, zOptBoolean2));
                                }
                            }
                            if (c7fpAYP != null || (abstractC187648sHA02 = c7fpAYP.A02(C9DE.class, "groups_ugc_metadata")) == null) {
                                strA0c = null;
                                if (c7fpAYP == null) {
                                    numA0X = null;
                                    if (c7fpAYP != null) {
                                        jSONObject = c7fpAYP.A00;
                                        if (!jSONObject.isNull("bot_proactive_nudge_type")) {
                                            numA0X2 = AbstractC93744aC.A0X("bot_proactive_nudge_type", jSONObject);
                                        } else {
                                            numA0X2 = null;
                                            if (c7fpAYP != null) {
                                            }
                                        }
                                        strA0A6 = c7fpAYP.A0A(AbstractC165597oP.A00(735));
                                    }
                                }
                                return new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, A00(c7fpAYP), immutableListA04, num, numA0X, numA0X2, Integer.valueOf(interfaceC165077nI.AaK(i)), lA0Z, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strA0c, string, strA0A6, arrayListA1R, z3);
                            }
                            strA0c = AbstractC93764aE.A0c("share_to_comment_uri", abstractC187648sHA02.A00);
                            jSONObject2 = c7fpAYP.A00;
                            if (!(!jSONObject2.isNull("bot_proactive_message_type"))) {
                                numA0X = AbstractC93744aC.A0X("bot_proactive_message_type", jSONObject2);
                            }
                            jSONObject = c7fpAYP.A00;
                            if (!jSONObject.isNull("bot_proactive_nudge_type")) {
                            }
                            strA0A6 = c7fpAYP.A0A(AbstractC165597oP.A00(735));
                            return new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, A00(c7fpAYP), immutableListA04, num, numA0X, numA0X2, Integer.valueOf(interfaceC165077nI.AaK(i)), lA0Z, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strA0c, string, strA0A6, arrayListA1R, z3);
                        }
                        strA0A5 = null;
                        z3 = false;
                        arrayListA1R = null;
                        if (c7fpAYP != null) {
                            arrayListA1R = AnonymousClass177.A1R(immutableListA06);
                            it = immutableListA06.iterator();
                            while (it.hasNext()) {
                            }
                        }
                        if (c7fpAYP != null) {
                            strA0c = null;
                            if (c7fpAYP == null) {
                                jSONObject2 = c7fpAYP.A00;
                                if (!(!jSONObject2.isNull("bot_proactive_message_type"))) {
                                }
                                jSONObject = c7fpAYP.A00;
                                if (!jSONObject.isNull("bot_proactive_nudge_type")) {
                                }
                                strA0A6 = c7fpAYP.A0A(AbstractC165597oP.A00(735));
                            }
                        }
                        return new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, A00(c7fpAYP), immutableListA04, num, numA0X, numA0X2, Integer.valueOf(interfaceC165077nI.AaK(i)), lA0Z, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strA0c, string, strA0A6, arrayListA1R, z3);
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C1299569u c1299569u = C1299569u.A00;
                C1299669v c1299669v = C1299669v.A00;
                C1299869x c1299869x = C1299869x.A00;
                C1300069z c1300069z = C1300069z.A00;
                C6A1 c6a1 = C6A1.A00;
                C6A3 c6a3 = C6A3.A00;
                final C67T c67t8 = new C67T(context3, fbUserSession, threadKey) { // from class: X.686
                    public static final String[] A05 = {"https://www.instagram.com/", "https://www.facebook.com/", "https://fb.me/", "fb://", "fb-biz-internal://"};
                    public final Context A00;
                    public final FbUserSession A01;
                    public final ThreadKey A04;
                    public final C273418w A03 = C273518x.A00(65574);
                    public final C273418w A02 = C273318u.A00(66182);

                    {
                        this.A00 = context3;
                        this.A01 = fbUserSession;
                        this.A04 = threadKey;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
                    @Override // p000X.C67T
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                        String strBIV;
                        EnumC130866Dq enumC130866Dq;
                        C8Y9 c8y9AYC;
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(capabilities, 6);
                        C24750yX.A0G(c6d4, 7);
                        if (!interfaceC165077nI.BV5(i) || interfaceC165077nI.BWJ(i) || (strBIV = interfaceC165077nI.BIV(i)) == null || strBIV.length() <= 0) {
                            return null;
                        }
                        Integer numAYD = interfaceC165077nI.AYD(i);
                        int iAzB = interfaceC165077nI.AzB(i);
                        String strAzS = interfaceC165077nI.AzS(i);
                        Integer numAYE = interfaceC165077nI.AYE(i);
                        Long lA0b = numAYE != null ? C18O.A0b(numAYE) : null;
                        String strAYG = interfaceC165077nI.AYG(i);
                        String strAYH = interfaceC165077nI.AYH(i);
                        String strAXK = interfaceC165077nI.AXK(i);
                        Long lA0Z = null;
                        if (strAXK != null && strAXK.length() != 0) {
                            String[] strArr = A05;
                            int i3 = 0;
                            while (!C24750yX.A0W(strArr[i3], 1, strAXK)) {
                                i3++;
                                if (i3 >= 5) {
                                    strAXK = null;
                                    break;
                                }
                            }
                        } else {
                            strAXK = null;
                            break;
                        }
                        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                        Long lAYF = interfaceC165077nI.AYF(i);
                        if (lAYF == null) {
                            if (interfaceC113135SiB8u != null && (c8y9AYC = interfaceC113135SiB8u.AYC()) != null) {
                                lA0Z = AbstractC93744aC.A0Z("target_id", c8y9AYC.A00);
                            }
                            lAYF = lA0Z;
                        }
                        FbUserSession fbUserSession2 = this.A01;
                        boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159629171436822L);
                        String str = strAYH == null ? "" : strAYH;
                        ThreadKey threadKey2 = this.A04;
                        if (str.equals("admin_msg_view_genai_task")) {
                            ((C27834D8r) C272118f.A01(69309)).A02(EnumC26017CNr.ADMIN_TEXT, EnumC26019CNt.ADMIN_MESSAGE, threadKey2, lAYF, lA0b, AbstractC93754aD.A0s(lA0b));
                        }
                        C6FR c6fr = new C6FR();
                        if (iAzB == 2 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325484770712102L) && (strBIV = ((Resources) this.A03.A00.get()).getString(2132022287)) == null) {
                            C24750yX.A0F(strBIV);
                        }
                        c6fr.A02 = strBIV;
                        if (C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_lead") || C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_order")) {
                            enumC130866Dq = EnumC130866Dq.A0B;
                        } else if (C24750yX.areEqual(strAYH, "admin_msg_faq_fuzzy_match")) {
                            enumC130866Dq = EnumC130866Dq.A05;
                        } else if (C24750yX.areEqual(strAYH, "admin_add_knowledge")) {
                            enumC130866Dq = EnumC130866Dq.A07;
                        } else if (C24750yX.areEqual(strAYH, "admin_msg_change_thread_limit_sharing_permission")) {
                            enumC130866Dq = EnumC130866Dq.A0K;
                        } else if (numAYD != null && numAYD.intValue() == 15) {
                            enumC130866Dq = EnumC130866Dq.A04;
                        } else if (iAzB == 2) {
                            enumC130866Dq = EnumC130866Dq.A0D;
                        } else if (iAzB == 13) {
                            enumC130866Dq = EnumC130866Dq.A0A;
                        } else if (iAzB == 34) {
                            enumC130866Dq = EnumC130866Dq.A0J;
                        } else if (iAzB == 46) {
                            enumC130866Dq = EnumC130866Dq.A0O;
                        } else if (iAzB == 51) {
                            enumC130866Dq = EnumC130866Dq.A0I;
                        } else if (iAzB == 54) {
                            enumC130866Dq = EnumC130866Dq.A0P;
                        } else if (iAzB != 57) {
                            if (iAzB == 26) {
                                enumC130866Dq = EnumC130866Dq.A0G;
                            } else if (iAzB == 27 || iAzB == 31) {
                                enumC130866Dq = EnumC130866Dq.A0C;
                            } else if (iAzB != 32) {
                                switch (iAzB) {
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                        enumC130866Dq = EnumC130866Dq.A0E;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                        enumC130866Dq = EnumC130866Dq.A0F;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                        enumC130866Dq = EnumC130866Dq.A0L;
                                        break;
                                    default:
                                        enumC130866Dq = EnumC130866Dq.A03;
                                        break;
                                }
                            } else {
                                enumC130866Dq = EnumC130866Dq.A06;
                            }
                        }
                        c6fr.A01 = enumC130866Dq;
                        c6fr.A03 = (iAzB == 2 && zAc43) ? AbstractC93744aC.A06(this.A03).getString(2132022289) : null;
                        c6fr.A04 = iAzB != 2 ? iAzB == 26 : zAc43;
                        C6FT c6ft = (C6FT) this.A02.A00.get();
                        Context context42 = this.A00;
                        if (strAzS == null) {
                            C24750yX.A0F(strAzS);
                        }
                        c6fr.A00 = c6ft.A01(context42, fbUserSession2, capabilities, lA0b, lAYF, strAzS, strAYG, strAYH, strAXK, iAzB);
                        return c6fr;
                    }
                };
                C68G c68g36 = new C68G(fbUserSession, c67t8) { // from class: X.6A5
                    public final C67T A00;
                    public final FbUserSession A01;
                    public final InterfaceC21907AcR A02 = C6A6.A00;

                    {
                        this.A00 = c67t8;
                        this.A01 = fbUserSession;
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A02;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
                    @Override // p000X.C68G
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(interfaceC161537hH, 4);
                        C24750yX.A0G(interfaceC163177k1, 5);
                        C24750yX.A0G(c6d4, 6);
                        boolean z3 = false;
                        if (interfaceC165077nI.BV5(i)) {
                            if (C24750yX.areEqual(interfaceC165077nI.AYH(i), "admin_msg_poll_details")) {
                                z3 = true;
                            } else if (c6dj != 0) {
                                ECS ecs = (ECS) c6dj;
                                if (C18N.A04(ecs) != 0 && c6dj.AZp(0) == 7 && C24750yX.areEqual(ecs.mResultSet.getString(0, 45), C18M.A00(616))) {
                                }
                            }
                        }
                        if (z3) {
                            C67T c67t9 = this.A00;
                            int i2 = c6d4.A01;
                            Capabilities capabilities = Capabilities.A02;
                            AbstractC187598s8 abstractC187598s8A4p = c67t9.A4p(c186328po, null, interfaceC165077nI, interfaceC21890AcA, capabilities, c6d4, i, i2);
                            if (abstractC187598s8A4p != null) {
                                C6B2 c6b2 = (C6B2) AbstractC272018e.A05(69087);
                                String strAzS = interfaceC165077nI.AzS(i);
                                C24750yX.A0C(strAzS);
                                abstractC187598s8A4p.A08 = strAzS;
                                C130856Dp c130856Dp = new C130856Dp((C6FR) abstractC187598s8A4p);
                                C6BA c6ba = C6BA.A00;
                                C24750yX.A0D(c6ba);
                                InterfaceC164647mX interfaceC164647mXCjJ = c6b2.CjJ(c6ba, capabilities, c130856Dp);
                                C24750yX.A0K(interfaceC164647mXCjJ, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.admin.AdminMessage");
                                return new C9IU((C130856Dp) interfaceC164647mXCjJ);
                            }
                        }
                        return null;
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C6A7 c6a7 = C6A7.A00;
                C6A9 c6a9 = C6A9.A00;
                final ?? r2 = new Object() { // from class: X.6AB
                };
                C68G c68g37 = new C68G(fbUserSession, r2) { // from class: X.6AC
                    public final FbUserSession A00;
                    public final C6AB A02;
                    public final C273418w A01 = C273518x.A00(65574);
                    public final InterfaceC21907AcR A04 = C6AD.A00;
                    public final Set A03 = AbstractC061004r.A0G(new Integer[]{4, 6});

                    {
                        this.A00 = fbUserSession;
                        this.A02 = r2;
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A04;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000X.C68G
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        String string;
                        C9ZE c9ze;
                        C62112rg c62112rgA0A;
                        C24750yX.A0G(c6d4, 6);
                        if (c6dj == 0) {
                            return null;
                        }
                        ECS ecs = (ECS) c6dj;
                        if (ecs.mResultSet.getCount() == 0) {
                            return null;
                        }
                        int i2 = 0;
                        if (c6dj.AZp(0) != 7) {
                            return null;
                        }
                        Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 178);
                        if (AbstractC12100Xa.A15(this.A03, nullableInteger) && (string = ecs.mResultSet.getString(0, 179)) != null) {
                            C9YY c9yy = C9YY.A06;
                            C9YY[] c9yyArrValues = C9YY.values();
                            int length = c9yyArrValues.length;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                C9YY c9yy2 = c9yyArrValues[i2];
                                String strName = c9yy2.name();
                                if (strName != null && strName.equalsIgnoreCase(string)) {
                                    c9yy = c9yy2;
                                    break;
                                }
                                i2++;
                            }
                            EnumC179168bY enumC179168bY = c9yy.category;
                            if (enumC179168bY != EnumC179168bY.A02 || C18N.A1X(C1CO.A03(), 72340752641890128L)) {
                                if (C5OR.A05(c6d4.A01)) {
                                    AbstractC272018e.A05(148061);
                                    String strA00 = A0D.A00(nullableInteger, string);
                                    if (strA00 != null) {
                                        C9ZE[] c9zeArrValues = C9ZE.values();
                                        int length2 = c9zeArrValues.length;
                                        for (int i3 = 0; i3 < length2; i3++) {
                                            c9ze = c9zeArrValues[i3];
                                            String strName2 = c9ze.name();
                                            if (strName2 != null && strName2.equalsIgnoreCase(strA00)) {
                                                break;
                                            }
                                        }
                                        c9ze = null;
                                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1891));
                                        if (c62112rgA0A.isSampled() && c9ze != null) {
                                            c62112rgA0A.A5q(c9ze, "inform_treatment_type");
                                            c62112rgA0A.A7f("inform_treatment_name", string);
                                            c62112rgA0A.Beo();
                                        }
                                    } else {
                                        c9ze = null;
                                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1891));
                                        if (c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A5q(c9ze, "inform_treatment_type");
                                            c62112rgA0A.A7f("inform_treatment_name", string);
                                            c62112rgA0A.Beo();
                                        }
                                    }
                                }
                                return new C186408pw(enumC179168bY.A01(), AbstractC93744aC.A0k(AbstractC93744aC.A06(this.A01), enumC179168bY.A00(null)));
                            }
                        }
                        return null;
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C6AE c6ae = C6AE.A01;
                C6AG c6ag = C6AG.A00;
                final List listA02 = C67H.A02(fbUserSession, threadKey, c67h);
                C68G c68g38 = new C68G(fbUserSession, listA02) { // from class: X.6AT
                    public final List A00;
                    public final FbUserSession A01;
                    public final InterfaceC21907AcR A02 = C69U.A00;

                    {
                        this.A01 = fbUserSession;
                        this.A00 = listA02;
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A02;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000X.C68G
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                            return null;
                        }
                        return C6SH.A00.A00(c6dj, "XmaCustomTemplateMetadataAdder", this.A00, false);
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C6AU c6au = C6AU.A00;
                C6AW c6aw = C6AW.A01;
                boolean zA12 = threadKey.A12();
                System.arraycopy(new C68G[]{c69l, c68g32, c68g33, c1298269h, c1298469j, c68g34, c1298969o, null, c1299169q, c68g35, c1299569u, c1299669v, c1299869x, c1300069z, c6a1, c6a3, c68g36, c6a7, c6a9, c68g37, c6ae, c6ag, c68g38, c6au, c6aw, (!zA12 || zA0q) ? C6AY.A00 : null, new C68G(fbUserSession, threadKey) { // from class: X.5Su
                    public final FbUserSession A00;
                    public final C113205Sr A01;
                    public final C130036Ac A02;
                    public final C130046Ad A03;
                    public final InterfaceC21907AcR A04 = C130016Aa.A00;

                    public C5Su(final FbUserSession fbUserSession2, final ThreadKey threadKey2) {
                        this.A00 = fbUserSession2;
                        this.A01 = (C113205Sr) C1C7.A02(null, fbUserSession2, 82407);
                        this.A02 = ((C130026Ab) C1C7.A02(null, fbUserSession2, 68488)).A00(threadKey2);
                        this.A03 = (C130046Ad) C1C7.A02(null, fbUserSession2, 69469);
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A04;
                    }

                    @Override // p000X.C68G
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                        C24750yX.A0G(c186328po, 0);
                        C24750yX.A0G(interfaceC165077nI, 1);
                        C24750yX.A0G(interfaceC21890AcA, 3);
                        C24750yX.A0G(interfaceC161537hH, 4);
                        C24750yX.A0G(interfaceC163177k1, 5);
                        C24750yX.A0G(c6d4, 6);
                        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                        String strAzS = interfaceC165077nI.AzS(i);
                        C24750yX.A0C(strAzS);
                        boolean zA01 = this.A01.A01();
                        C130046Ad c130046Ad = this.A03;
                        C130036Ac c130036Ac = this.A02;
                        String strAzS2 = interfaceC165077nI.AzS(i);
                        C24750yX.A0C(strAzS2);
                        List list = (List) ((Map) c130036Ac.A01.getValue()).get(strAzS2);
                        if (list == null) {
                            list = C17700kr.A00;
                        }
                        return AbstractC113235Sv.A00(interfaceC113135SiB8u, c6dj, c130046Ad, strAzS, list, zA01);
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                }}, 0, c68gArr3, 0, 27);
                C130056Ae c130056Ae = C130056Ae.A00;
                C130076Ag c130076Ag = (!zA12 || zA0q || threadKey2.A1L()) ? C130076Ag.A00 : null;
                C68G c68g39 = new C68G(fbUserSession2, threadKey2) { // from class: X.6Ai
                    public final FbUserSession A00;
                    public final ThreadKey A02;
                    public final InterfaceC21907AcR A03 = C130106Aj.A00;
                    public final C273418w A01 = C273518x.A00(69022);

                    {
                        this.A00 = fbUserSession2;
                        this.A02 = threadKey2;
                    }

                    private final C186338pp A00(InterfaceC1519178w interfaceC1519178w, C139816gW c139816gW, List list) {
                        InterfaceC1519178w interfaceC1519178w2;
                        C186418px c186418px = (C186418px) AbstractC12100Xa.A0a(list, 0);
                        if (c186418px != null && (interfaceC1519178w2 = (InterfaceC1519178w) c186418px.A00) != null && (interfaceC1519178w2 instanceof C130906Du)) {
                            String str = ((C130906Du) interfaceC1519178w2).A06;
                            if (AbstractC18140lj.A0c(str, C6FS.A0E.actionName, true) || AbstractC18140lj.A0c(str, C6FS.A0F.actionName, true)) {
                                return new C186338pp(interfaceC1519178w, c139816gW, list);
                            }
                        }
                        return null;
                    }

                    @Override // p000X.C68G
                    public InterfaceC21907AcR Auz() {
                        return this.A03;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
                    
                        if (r9 == null) goto L43;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0238  */
                    @Override // p000X.C68G
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws Resources.NotFoundException, UnsupportedEncodingException {
                        C139066fH c139066fHA0E;
                        C139816gW c139816gW;
                        InterfaceC1519178w interfaceC1519178wA01;
                        InterfaceC1519178w c130906Du;
                        List listA0C4;
                        AbstractC187648sH abstractC187648sHA02;
                        C139056fG c139056fGAgD;
                        InterfaceC165277nf interfaceC165277nfA0H;
                        C9DZ c9dzAAJ;
                        C9DQ c9dqA0E;
                        String strA0A;
                        C9DZ c9dzAAJ2;
                        C9DQ c9dqA0E2;
                        AbstractC187648sH abstractC187648sH;
                        String strA0A2;
                        Uri uriA0H;
                        InterfaceC165277nf interfaceC165277nfA0H2;
                        C9DZ c9dzAAJ3;
                        C9DQ c9dqA0E3;
                        AbstractC187648sH abstractC187648sH2;
                        C7G2 c7g2;
                        AbstractC187648sH abstractC187648sHA022;
                        String strA0A3;
                        Uri uriA04;
                        C186338pp c186338ppA00 = null;
                        if (c6dj != 0) {
                            ECS ecs = (ECS) c6dj;
                            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
                                InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                                if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null) {
                                    c139066fHA0E = c139056fGAgD.A0E();
                                    if (c139066fHA0E != null && (interfaceC165277nfA0H = c139066fHA0E.A0H()) != null && interfaceC165277nfA0H.AAJ() != null) {
                                        c139816gW = null;
                                        if (!C18N.A1X(C1CO.A08(), 2342168360840354089L) && (interfaceC165277nfA0H2 = c139066fHA0E.A0H()) != null && (c9dzAAJ3 = interfaceC165277nfA0H2.AAJ()) != null && (c9dqA0E3 = c9dzAAJ3.A0E()) != null && (abstractC187648sH2 = (AbstractC187648sH) AbstractC12100Xa.A0a(c9dqA0E3.A07("attributions", C7G3.class), 0)) != null && (abstractC187648sHA022 = (c7g2 = new C7G2(abstractC187648sH2.A00)).A02(C7G1.class, "image")) != null && (strA0A3 = new C7A7(abstractC187648sHA022.A00).A0A("url")) != null) {
                                            try {
                                                uriA04 = C0C4.A04(strA0A3);
                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                                uriA04 = null;
                                            }
                                            String strA0A4 = c7g2.A0A("title");
                                            if (strA0A4 == null) {
                                                strA0A4 = "";
                                            }
                                            if (strA0A4.length() > 0) {
                                                String strA0A5 = c7g2.A0A("title");
                                                if (strA0A5 == null) {
                                                    strA0A5 = "";
                                                }
                                                String strA0A6 = c7g2.A0A("subtitle");
                                                if (strA0A6 == null) {
                                                    strA0A6 = "";
                                                }
                                                c139816gW = new C139816gW(uriA04, C6SD.A04, C0RG.A00, strA0A5, strA0A6);
                                            } else {
                                                String strA0A7 = c7g2.A0A("subtitle");
                                                if (strA0A7 == null) {
                                                    strA0A7 = "";
                                                }
                                                if (strA0A7.length() > 0 || uriA04 != null) {
                                                }
                                            }
                                        }
                                        InterfaceC165277nf interfaceC165277nfA0H3 = c139066fHA0E.A0H();
                                        c130906Du = (interfaceC165277nfA0H3 == null || (c9dzAAJ2 = interfaceC165277nfA0H3.AAJ()) == null || (c9dqA0E2 = c9dzAAJ2.A0E()) == null || (abstractC187648sH = (AbstractC187648sH) AbstractC12100Xa.A0a(c9dqA0E2.A07("attributions", C7G3.class), 0)) == null || (strA0A2 = new C7G2(abstractC187648sH.A00).A0A("search_query_url")) == null || (uriA0H = AbstractC93754aD.A0H(strA0A2, C6S9.A03)) == null) ? C6FS.A1W : new C130906Du(uriA0H, uriA0H, null, null, null, "xma_open_native");
                                        InterfaceC165277nf interfaceC165277nfA0H4 = c139066fHA0E.A0H();
                                        if (interfaceC165277nfA0H4 == null || (c9dzAAJ = interfaceC165277nfA0H4.AAJ()) == null || (c9dqA0E = c9dzAAJ.A0E()) == null || (strA0A = c9dqA0E.A0A("sources_url")) == null) {
                                            listA0C4 = C17700kr.A00;
                                        } else {
                                            C03L c03l = new C03L("\\[[^\\]]*\\]");
                                            String strDecode = URLDecoder.decode(strA0A, "UTF-8");
                                            C24750yX.A0F(strDecode);
                                            Uri uri = Uri.parse(c03l.A03(strDecode, C160967gM.A00));
                                            C24750yX.A0C(uri);
                                            String queryParameter = uri.getQueryParameter("header");
                                            if (queryParameter == null) {
                                                queryParameter = AbstractC93744aC.A0k(AbstractC93744aC.A06(C6S9.A00), 2132026584);
                                            }
                                            listA0C4 = C24750yX.A07(new C186418px(new C130906Du(uri, uri, null, null, null, C6FS.A0F.actionName), queryParameter));
                                        }
                                    }
                                    return A00(c130906Du, c139816gW, listA0C4);
                                }
                                c139066fHA0E = null;
                                if (this.A02.A15()) {
                                    c186338ppA00 = A00(C6S9.A03(c139066fHA0E), C6S9.A04((c139066fHA0E == null || (abstractC187648sHA02 = c139066fHA0E.A02(C139226fX.class, "header")) == null) ? null : new C7AB(abstractC187648sHA02.A00)), C6S9.A01.A07(c139066fHA0E));
                                }
                                String string = ecs.mResultSet.getString(0, 151);
                                if (string == null) {
                                    string = "";
                                }
                                String string2 = ecs.mResultSet.getString(0, 152);
                                if (string2 == null) {
                                    string2 = "";
                                }
                                C0M4 c0m42 = this.A01.A00;
                                Uri uriA02 = ((C134166Rq) c0m42.get()).A02(c6dj);
                                c139816gW = ((string.length() > 0 || string2.length() > 0 || uriA02 != null) && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168360840354089L)) ? new C139816gW(uriA02, C6SD.A04, C0RG.A00, string, string2) : null;
                                C134166Rq c134166Rq = (C134166Rq) c0m42.get();
                                String string3 = ecs.mResultSet.getString(0, 42);
                                if (string3 == null) {
                                    interfaceC1519178wA01 = C6FS.A1W;
                                } else {
                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                    FbUserSession fbUserSession2 = C19p.A07;
                                    C1BN.A06(interfaceC90234Iy);
                                    interfaceC1519178wA01 = C134166Rq.A01(c134166Rq, ecs.mResultSet.getNullableInteger(0, 40), ecs.mResultSet.getNullableLong(0, 100), string3, c6dj.AjB(), ecs.mResultSet.getString(0, 97));
                                }
                                c130906Du = interfaceC1519178wA01;
                                C134166Rq c134166Rq2 = (C134166Rq) c0m42.get();
                                listA0C4 = AbstractC061004r.A0C(new C186418px[]{C134166Rq.A00(c134166Rq2, new C22457Alx(0, 37, c6dj), new C22457Alx(0, 38, c6dj), new C22457Alx(0, 39, c6dj), new C22457Alx(0, 40, c6dj), new C22457Alx(0, 41, c6dj), new C22457Alx(0, 42, c6dj)), C134166Rq.A00(c134166Rq2, new C22457Alx(0, 43, c6dj), new C22457Alx(0, 44, c6dj), new C22457Alx(0, 45, c6dj), new C22457Alx(0, 28, c6dj), new C22457Alx(0, 29, c6dj), new C22457Alx(0, 30, c6dj)), C134166Rq.A00(c134166Rq2, new C22457Alx(0, 31, c6dj), new C22457Alx(0, 32, c6dj), new C22457Alx(0, 33, c6dj), new C22457Alx(0, 34, c6dj), new C22457Alx(0, 35, c6dj), new C22457Alx(0, 36, c6dj))});
                                return A00(c130906Du, c139816gW, listA0C4);
                            }
                        }
                        return c186338ppA00;
                    }

                    @Override // p000X.C68G
                    public Integer BAX() {
                        return null;
                    }
                };
                C130116Ak c130116Ak = C130116Ak.A00;
                C130136Am c130136Am = C130136Am.A00;
                C130146An c130146An = C130146An.A00;
                c67h.A0A.A00.get();
                System.arraycopy(new C68G[]{c130056Ae, c130076Ag, c68g39, c130116Ak, c130136Am, null, c130146An, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342711147504685L) ? C130176Aq.A00 : null, C130196As.A00}, 0, c68gArr3, 27, 9);
                final ArrayList arrayListA0e = AbstractC12100Xa.A0e(AbstractC061004r.A0C(c68gArr3), collectionA1F);
                final List listA0C4 = AbstractC061004r.A0C(new InterfaceC164037lT[]{C130206At.A00, C130216Au.A00, C159547dw.A00});
                final List listA01 = C67H.A01(fbUserSession2, threadKey2, c67h);
                final InterfaceC163237k7 interfaceC163237k7 = new InterfaceC163237k7(listA01) { // from class: X.6Ax
                    public final List A00;

                    {
                        this.A00 = listA01;
                    }

                    @Override // p000X.InterfaceC163237k7
                    public ImmutableList Ciy(ImmutableList immutableList) {
                        C24750yX.A0G(immutableList, 0);
                        Iterator it = this.A00.iterator();
                        while (it.hasNext()) {
                            immutableList = ((InterfaceC163237k7) it.next()).Ciy(immutableList);
                        }
                        return immutableList;
                    }
                };
                final InterfaceC163117jv interfaceC163117jv12 = c67h.A0F;
                final HOV hov = new HOV(context, fbUserSession2, interfaceC163117jv12, c68f, interfaceC163237k7, immutableListBuild, arrayListA0e, listA0C4) { // from class: X.6Ay
                    public Number A00;
                    public List A01;
                    public final FbUserSession A02;
                    public final C273418w A03;
                    public final C273418w A04;
                    public final InterfaceC163117jv A05;
                    public final C130266Az A06;
                    public final C68F A07;
                    public final InterfaceC163237k7 A08;
                    public final List A09;
                    public final Context A0A;

                    {
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(interfaceC163117jv12, 7);
                        this.A0A = context;
                        this.A07 = c68f;
                        this.A09 = listA0C4;
                        this.A05 = interfaceC163117jv12;
                        this.A02 = fbUserSession2;
                        AbstractC272018e.A0F((C4MP) new C271918d(context, 146).get());
                        try {
                            C130266Az c130266Az = new C130266Az(context, fbUserSession2, immutableListBuild, arrayListA0e);
                            AbstractC272018e.A0D();
                            this.A06 = c130266Az;
                            this.A08 = interfaceC163237k7;
                            this.A03 = C273318u.A00(68595);
                            this.A04 = C273318u.A01(context, 67097);
                        } catch (Throwable th) {
                            AbstractC272018e.A0D();
                            throw th;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:117:0x036f  */
                    /* JADX WARN: Removed duplicated region for block: B:128:0x03d3  */
                    /* JADX WARN: Removed duplicated region for block: B:131:0x03f0  */
                    /* JADX WARN: Removed duplicated region for block: B:159:0x0471  */
                    /* JADX WARN: Removed duplicated region for block: B:162:0x047f  */
                    /* JADX WARN: Removed duplicated region for block: B:177:0x04ba  */
                    /* JADX WARN: Removed duplicated region for block: B:184:0x04d5  */
                    /* JADX WARN: Removed duplicated region for block: B:209:0x0552  */
                    /* JADX WARN: Removed duplicated region for block: B:218:0x0592  */
                    /* JADX WARN: Removed duplicated region for block: B:221:0x05bd  */
                    /* JADX WARN: Removed duplicated region for block: B:222:0x05bf  */
                    /* JADX WARN: Removed duplicated region for block: B:223:0x05c1  */
                    /* JADX WARN: Removed duplicated region for block: B:224:0x05c4  */
                    /* JADX WARN: Removed duplicated region for block: B:225:0x05c7  */
                    /* JADX WARN: Removed duplicated region for block: B:226:0x05ca  */
                    /* JADX WARN: Removed duplicated region for block: B:227:0x05cd  */
                    /* JADX WARN: Removed duplicated region for block: B:228:0x05d0  */
                    /* JADX WARN: Removed duplicated region for block: B:229:0x05d3  */
                    /* JADX WARN: Removed duplicated region for block: B:230:0x05d6  */
                    /* JADX WARN: Removed duplicated region for block: B:232:0x05dd  */
                    /* JADX WARN: Removed duplicated region for block: B:233:0x05e0  */
                    @Override // p000X.HOV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) throws Throwable {
                        int i;
                        ImmutableList immutableListBuild2;
                        Capabilities capabilitiesA00;
                        ArrayList arrayList;
                        ImmutableList.Builder builder2;
                        boolean z3;
                        C0M4 c0m42;
                        ImmutableList immutableListA08;
                        int iA01;
                        boolean z4;
                        boolean z5;
                        String str;
                        C6FS c6fs;
                        C6FS c6fs2;
                        C6FS c6fs3;
                        C6FS c6fs4;
                        C6FS c6fs5;
                        C6FS c6fs6;
                        C6FS c6fs7;
                        C6FS c6fs8;
                        C6FS c6fs9;
                        C6FS c6fs10;
                        C5TO c5to;
                        int iIntValue;
                        InterfaceC164647mX interfaceC164647mXA00;
                        C112255Nq c112255Nq = (C112255Nq) obj;
                        C24750yX.A0G(c112255Nq, 0);
                        C112265Nr c112265Nr = c112255Nq.A00;
                        C5O7 c5o7 = (C5O7) c112265Nr.A04;
                        if (c5o7 == null) {
                            ImmutableList immutableList = AbstractC130346Bj.A00;
                            C130356Bk c130356Bk = new C130356Bk();
                            c130356Bk.A02(immutableList);
                            c130356Bk.A01(C130366Bl.A00);
                            c130356Bk.A0E = c112265Nr.A05;
                            c130356Bk.A00 = c112265Nr.A02;
                            return new C130386Bn(c130356Bk);
                        }
                        C112415Ol c112415Ol = c5o7.A06;
                        final InterfaceC165077nI interfaceC165077nI = c112415Ol != null ? c112415Ol.A04 : null;
                        InterfaceC162797jO interfaceC162797jO = c5o7.A04;
                        if (((ECS) interfaceC162797jO).mResultSet.getCount() <= 0 || interfaceC165077nI == null) {
                            ImmutableList immutableList2 = AbstractC130346Bj.A00;
                            return AbstractC130346Bj.A00(c112265Nr, Capabilities.A02, null, ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of(), false);
                        }
                        C6D0.A01.execute(new Runnable() { // from class: X.6D2
                            public static final String __redex_internal_original_name = "CMCDCacheWriteHandler$processData$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0M4 c0m43 = C6D0.A00.A00;
                                if (((C1LO) c0m43.get()).A07 && ((C1LO) c0m43.get()).A06) {
                                    InterfaceC165077nI interfaceC165077nI2 = interfaceC165077nI;
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    int count = interfaceC165077nI2.getCount();
                                    for (int count2 = interfaceC165077nI2.getCount() > 32 ? interfaceC165077nI2.getCount() - 32 : 0; count2 < count; count2++) {
                                        String strBA4 = interfaceC165077nI2.BA4(count2);
                                        if (strBA4 != null) {
                                            arrayListA0t.add(strBA4);
                                        }
                                        String strBIV = interfaceC165077nI2.BIV(count2);
                                        if (strBIV != null) {
                                            arrayListA0t.add(strBIV);
                                        }
                                        String strBA6 = interfaceC165077nI2.BA6(count2);
                                        if (strBA6 != null) {
                                            arrayListA0t.add(strBA6);
                                        }
                                    }
                                    AbstractC48589NBf.A00(MG0.A02, arrayListA0t);
                                }
                            }
                        });
                        C6D4 c6d4 = new C6D4(interfaceC162797jO);
                        C02M.A05("MailboxMessageListAdapter.adapt", -1298567573);
                        int iA012 = C5OR.A01(interfaceC162797jO);
                        C0M4 c0m43 = this.A04.A00;
                        C6D5 c6d5 = (C6D5) c0m43.get();
                        FbUserSession fbUserSession2 = this.A02;
                        InterfaceC21890AcA interfaceC21890AcA = c5o7.A02;
                        C5W0 c5w0A06 = c6d5.A06(interfaceC21890AcA, iA012);
                        ImmutableList immutableListA082 = ((C6D5) c0m43.get()).A08(fbUserSession2, interfaceC21890AcA, iA012);
                        int iA00 = C03S.A00(AnonymousClass177.A1Q(immutableListA082, 10));
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                        Iterator<E> it = immutableListA082.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            linkedHashMap.put(((C5W0) next).A06, next);
                        }
                        C6D5 c6d52 = (C6D5) c0m43.get();
                        InterfaceC161537hH interfaceC161537hH = c5o7.A01;
                        C24750yX.A0G(interfaceC161537hH, 1);
                        C02M.A05("ParticipantAdapterUtil.getNonParticipantSenders", 177668794);
                        try {
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            int count = ((C112355Oc) interfaceC161537hH).mResultSet.getCount();
                            for (int i2 = 0; i2 < count; i2++) {
                                builder3.add((Object) C6D5.A03(interfaceC161537hH, c6d52, i2, iA012));
                            }
                            immutableListBuild2 = builder3.build();
                            C24750yX.A0C(immutableListBuild2);
                            C02M.A00(-1255822098);
                            int iA002 = C03S.A00(AnonymousClass177.A1Q(immutableListBuild2, 10));
                            if (iA002 < 16) {
                                iA002 = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA002);
                            Iterator<E> it2 = immutableListBuild2.iterator();
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                linkedHashMap2.put(((C5W0) next2).A06, next2);
                            }
                            capabilitiesA00 = ((C130706Cy) this.A03.A00.get()).A00(interfaceC162797jO, immutableListA082);
                            arrayList = new ArrayList();
                            C186328po c186328po = new C186328po(2, c5w0A06, linkedHashMap, linkedHashMap2);
                            builder2 = new ImmutableList.Builder();
                            z3 = false;
                            for (final int count2 = interfaceC165077nI.getCount() - 1; -1 < count2; count2--) {
                                C6DJ c6dj = (C6DJ) this.A05.AWM(interfaceC165077nI, count2);
                                C130266Az c130266Az = this.A06;
                                C24750yX.A0G(interfaceC21890AcA, 4);
                                C24750yX.A0G(capabilitiesA00, 8);
                                Iterator<E> it3 = c130266Az.A01.A00.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        interfaceC164647mXA00 = null;
                                        break;
                                    }
                                    AbstractC187598s8 abstractC187598s8A4p = ((C67T) it3.next()).A4p(c186328po, c6dj, interfaceC165077nI, interfaceC21890AcA, capabilitiesA00, c6d4, count2, iA012);
                                    if (abstractC187598s8A4p != null) {
                                        C1C7.A02(null, fbUserSession2, 66199);
                                        ((C6DW) c130266Az.A00.A00.get()).A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, abstractC187598s8A4p, count2, iA012);
                                        InterfaceC163177k1 interfaceC163177k1 = new InterfaceC163177k1(interfaceC165077nI, count2) { // from class: X.6DX
                                            public final int A00;
                                            public final InterfaceC165077nI A01;

                                            {
                                                this.A01 = interfaceC165077nI;
                                                this.A00 = count2;
                                            }

                                            @Override // p000X.InterfaceC163177k1
                                            public InterfaceC113135Si B8s() {
                                                return this.A01.B8u(this.A00);
                                            }
                                        };
                                        for (C68G c68g40 : c130266Az.A02) {
                                            Integer numBAX = c68g40.BAX();
                                            if (numBAX == null || capabilitiesA00.A00(numBAX.intValue())) {
                                                InterfaceC118405he interfaceC118405heB0E = c68g40.B0E(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, count2);
                                                if (interfaceC118405heB0E != null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166724457419344L)) {
                                                    abstractC187598s8A4p.A01(c68g40.Auz(), interfaceC118405heB0E);
                                                }
                                            }
                                        }
                                        interfaceC164647mXA00 = abstractC187598s8A4p.A00();
                                        if (interfaceC164647mXA00 != null) {
                                            builder2.add((Object) interfaceC164647mXA00);
                                            if (!z3) {
                                                z3 = false;
                                                if (interfaceC164647mXA00.B09(C130756De.A00) != null) {
                                                    z3 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                C18960nH.A0P("MailboxMessagesAdapter", "Unable to marshall message with id %s", interfaceC165077nI.AzS(count2));
                                arrayList.add(interfaceC164647mXA00);
                            }
                        } catch (Throwable th) {
                            th = th;
                            i = 159404301;
                        }
                        if (c5o7.A0B && c112415Ol != null && c112415Ol.A01 == 4) {
                            C68F c68f2 = this.A07;
                            C24750yX.A0G(interfaceC21890AcA, 0);
                            C24750yX.A0G(capabilitiesA00, 2);
                            boolean z6 = c68f2.A09;
                            List listA0C5 = z6 ? AbstractC061004r.A0C(new C6FX[]{C68F.A00(c6d4.A05, c6d4.A0I), C68F.A00(c6d4.A06, c6d4.A0J), C68F.A00(c6d4.A07, c6d4.A0K), C68F.A00(c6d4.A08, c6d4.A0L), C68F.A00(c6d4.A09, c6d4.A0M)}) : C17700kr.A00;
                            C0M4 c0m44 = c68f2.A02.A00;
                            C0C9 c0c9 = (C0C9) c0m44.get();
                            FbUserSession fbUserSession3 = c68f2.A01;
                            Long l = c6d4.A0E;
                            String strA04 = ((C0C9) c0m44.get()).A04(l, c6d4.A0Q, c6d4.A0R, c0c9.A05(l != null ? l.longValue() : 0L) && C18N.A1X(c68f2.A06, 72342036837048479L));
                            String str2 = c6d4.A0P;
                            if (str2 != null && str2.length() != 0) {
                                if (((ECS) interfaceC21890AcA).mResultSet.getCount() == 1 && (iA012 == 1 || iA012 == 15)) {
                                    c0m42 = c68f2.A03.A00;
                                    immutableListA08 = ImmutableList.m411of((Object) ((C6D5) c0m42.get()).A07(interfaceC21890AcA, 0, iA012));
                                } else {
                                    c0m42 = c68f2.A03.A00;
                                    immutableListA08 = ((C6D5) c0m42.get()).A08(fbUserSession3, interfaceC21890AcA, iA012);
                                }
                                List listCj5 = !z6 ? C17700kr.A00 : c68f2.A07.Cj5(c68f2.A00, interfaceC21890AcA, c6d4, listA0C5);
                                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession3;
                                if (fbUserSessionImpl.A04) {
                                    iA01 = -1;
                                } else {
                                    c0m42.get();
                                    iA01 = C6D5.A01(interfaceC21890AcA, fbUserSessionImpl.A00);
                                }
                                CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) ((C6D5) c0m42.get()).A07(interfaceC21890AcA, iA01, iA012).A02().A00(CommunityRoleParticipantMetadata.A01);
                                EnumC182658ij enumC182658ij = communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null;
                                Integer num = c6d4.A04;
                                Integer num2 = c6d4.A03;
                                boolean zA03 = C5OR.A03(iA012);
                                boolean z7 = zA03 && (num == null || !((iIntValue = num.intValue()) == 1 || iIntValue == 3)) && (num2 == null || num2.intValue() != 2);
                                if ((iA012 == 152 || z7) && capabilitiesA00.A00(81) && capabilitiesA00.A00(60)) {
                                    boolean z8 = enumC182658ij == EnumC182658ij.A02;
                                    boolean zA00 = capabilitiesA00.A00(136);
                                    boolean z9 = c68f2.A08;
                                    if (z9 && immutableListA08.size() == 1) {
                                        Object objA0U = AbstractC12100Xa.A0U(immutableListA08);
                                        C24750yX.A0C(objA0U);
                                        C0M4 c0m45 = c68f2.A05.A00;
                                        c0m45.get();
                                        if (C6FZ.A00(((C5W0) objA0U).A01(), false)) {
                                            c0m45.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323015163858659L)) {
                                                z4 = true;
                                                if (!C68F.A0A.contains(((C6DA) ((C5W0) immutableListA08.get(0)).A02().A01(C6DA.A01, C6DA.A02)).A00)) {
                                                }
                                                if (((MobileConfigUnsafeContext) ((C32652FTm) c68f2.A04.A00.get()).A00).Ac4(72342504988812113L)) {
                                                }
                                                C6FY c6fy = new C6FY();
                                                c6fy.A06 = str2;
                                                C24750yX.A0G(listCj5, 0);
                                                c6fy.A07 = listCj5;
                                                C24750yX.A0F(immutableListA08);
                                                C24750yX.A0G(immutableListA08, 0);
                                                c6fy.A01 = immutableListA08;
                                                c6fy.A00 = capabilitiesA00;
                                                str = c6d4.A0O;
                                                if (str == null) {
                                                    c6fy.A05((str == null && iA012 == 152) ? enumC182658ij == EnumC182658ij.A02 ? C6FS.A0m : C6FS.A1s : null);
                                                    c6fs = C6FS.A1E;
                                                    if (str != null) {
                                                        c6fs = null;
                                                        c6fy.A05(c6fs);
                                                        c6fs2 = C6FS.A2B;
                                                        if (!zA00) {
                                                            c6fs2 = null;
                                                            c6fy.A05(c6fs2);
                                                            C6FS c6fs11 = C6FS.A0s;
                                                            if (!z4) {
                                                            }
                                                            c6fy.A05(c6fs11);
                                                            C6FS c6fs12 = C6FS.A03;
                                                            if (!capabilitiesA00.A00(27)) {
                                                            }
                                                            c6fy.A05(c6fs12);
                                                            c6fs3 = C6FS.A0T;
                                                            if (capabilitiesA00.A00(60)) {
                                                                c6fs3 = null;
                                                                c6fy.A05(c6fs3);
                                                                c6fs4 = C6FS.A1o;
                                                                if (capabilitiesA00.A00(26)) {
                                                                    c6fs4 = null;
                                                                    c6fy.A05(c6fs4);
                                                                    c6fs5 = C6FS.A0b;
                                                                    if (capabilitiesA00.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS)) {
                                                                        c6fs5 = null;
                                                                        c6fy.A05(c6fs5);
                                                                        C6FS c6fs13 = C6FS.A0V;
                                                                        if (!zA00) {
                                                                        }
                                                                        c6fy.A05(c6fs13);
                                                                        c6fs6 = C6FS.A0W;
                                                                        if (zA00) {
                                                                            c6fs6 = null;
                                                                            c6fy.A05(c6fs6);
                                                                            C6FS c6fs14 = C6FS.A1u;
                                                                            if (!capabilitiesA00.A00(23)) {
                                                                            }
                                                                            c6fy.A05(c6fs14);
                                                                            c6fs7 = C6FS.A0f;
                                                                            if (iA012 == 201) {
                                                                                c6fs7 = null;
                                                                                c6fy.A05(c6fs7);
                                                                                c6fs8 = C6FS.A1x;
                                                                                if (iA012 == 201) {
                                                                                    c6fs8 = null;
                                                                                    c6fy.A05(c6fs8);
                                                                                    c6fs9 = C6FS.A1t;
                                                                                    if (iA012 == 201) {
                                                                                        c6fs9 = null;
                                                                                        c6fy.A05(c6fs9);
                                                                                        C6FS c6fs15 = C6FS.A0o;
                                                                                        if (!z8) {
                                                                                        }
                                                                                        c6fy.A05(c6fs15);
                                                                                        c6fs10 = C6FS.A0U;
                                                                                        C131156Fa c131156Fa = (C131156Fa) C272118f.A01(66149);
                                                                                        if (capabilitiesA00.A00(6)) {
                                                                                            c6fs10 = null;
                                                                                            c6fy.A05(c6fs10);
                                                                                            c6fy.A03 = strA04;
                                                                                            c6fy.A05 = str;
                                                                                            c6fy.A04 = c6d4.A0N;
                                                                                            c6fy.A02 = c6d4.A0B;
                                                                                            if (zA03) {
                                                                                            }
                                                                                            c6fy.A03("header");
                                                                                            builder2.add((Object) new C6Fb(c6fy));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        z4 = false;
                                        if (((MobileConfigUnsafeContext) ((C32652FTm) c68f2.A04.A00.get()).A00).Ac4(72342504988812113L)) {
                                            z5 = false;
                                            if (iA012 != 201) {
                                                z5 = true;
                                            }
                                        } else {
                                            z5 = z4;
                                        }
                                        C6FY c6fy2 = new C6FY();
                                        c6fy2.A06 = str2;
                                        C24750yX.A0G(listCj5, 0);
                                        c6fy2.A07 = listCj5;
                                        C24750yX.A0F(immutableListA08);
                                        C24750yX.A0G(immutableListA08, 0);
                                        c6fy2.A01 = immutableListA08;
                                        c6fy2.A00 = capabilitiesA00;
                                        str = c6d4.A0O;
                                        c6fy2.A05((str == null && iA012 == 152) ? enumC182658ij == EnumC182658ij.A02 ? C6FS.A0m : C6FS.A1s : null);
                                        c6fs = C6FS.A1E;
                                        if (str != null || iA012 != 152) {
                                            c6fs = null;
                                        }
                                        c6fy2.A05(c6fs);
                                        c6fs2 = C6FS.A2B;
                                        if (!zA00 || !z9 || immutableListA08.size() != 1 || ((C5W0) immutableListA08.get(0)).A00() != C2MA.NOT_BLOCKED || ((C5W0) immutableListA08.get(0)).A05 == C0RG.A0N || ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A05 == C0RG.A0B || ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A05 == C0RG.A0E || (!z5 && !capabilitiesA00.A00(8))) {
                                            c6fs2 = null;
                                        }
                                        c6fy2.A05(c6fs2);
                                        C6FS c6fs112 = C6FS.A0s;
                                        if (!z4) {
                                            c6fs112 = null;
                                        }
                                        c6fy2.A05(c6fs112);
                                        C6FS c6fs122 = C6FS.A03;
                                        if (!capabilitiesA00.A00(27)) {
                                            c6fs122 = null;
                                        }
                                        c6fy2.A05(c6fs122);
                                        c6fs3 = C6FS.A0T;
                                        if (capabilitiesA00.A00(60) || z8 || zA03) {
                                            c6fs3 = null;
                                        }
                                        c6fy2.A05(c6fs3);
                                        c6fs4 = C6FS.A1o;
                                        if (capabilitiesA00.A00(26) || iA012 == 152 || zA03) {
                                            c6fs4 = null;
                                        }
                                        c6fy2.A05(c6fs4);
                                        c6fs5 = C6FS.A0b;
                                        if (capabilitiesA00.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS) || !z7) {
                                            c6fs5 = null;
                                        }
                                        c6fy2.A05(c6fs5);
                                        C6FS c6fs132 = C6FS.A0V;
                                        if (!zA00) {
                                            c6fs132 = null;
                                        }
                                        c6fy2.A05(c6fs132);
                                        c6fs6 = C6FS.A0W;
                                        if (zA00 || !capabilitiesA00.A00(23)) {
                                            c6fs6 = null;
                                        }
                                        c6fy2.A05(c6fs6);
                                        C6FS c6fs142 = C6FS.A1u;
                                        if (!capabilitiesA00.A00(23)) {
                                            c6fs142 = null;
                                        }
                                        c6fy2.A05(c6fs142);
                                        c6fs7 = C6FS.A0f;
                                        if (iA012 == 201 || !capabilitiesA00.A00(239) || ((C5W0) immutableListA08.get(0)).A02().A00(C5TO.A0D) == null || !((MobileConfigUnsafeContext) c68f2.A06).Ac4(72340211476271584L)) {
                                            c6fs7 = null;
                                        }
                                        c6fy2.A05(c6fs7);
                                        c6fs8 = C6FS.A1x;
                                        if (iA012 == 201 || !capabilitiesA00.A00(244) || (c5to = (C5TO) ((C5W0) immutableListA08.get(0)).A02().A00(C5TO.A0D)) == null || c5to.A08 == null || !((MobileConfigUnsafeContext) c68f2.A06).Ac4(72339824933407809L)) {
                                            c6fs8 = null;
                                        }
                                        c6fy2.A05(c6fs8);
                                        c6fs9 = C6FS.A1t;
                                        if (iA012 == 201 || !capabilitiesA00.A00(84)) {
                                            c6fs9 = null;
                                        }
                                        c6fy2.A05(c6fs9);
                                        C6FS c6fs152 = C6FS.A0o;
                                        if (!z8) {
                                            c6fs152 = null;
                                        }
                                        c6fy2.A05(c6fs152);
                                        c6fs10 = C6FS.A0U;
                                        C131156Fa c131156Fa2 = (C131156Fa) C272118f.A01(66149);
                                        if (capabilitiesA00.A00(6) || !c131156Fa2.A01() || !((MobileConfigUnsafeContext) C131156Fa.A00(c131156Fa2)).Ac4(36323045230202680L)) {
                                            c6fs10 = null;
                                        }
                                        c6fy2.A05(c6fs10);
                                        c6fy2.A03 = strA04;
                                        c6fy2.A05 = str;
                                        c6fy2.A04 = c6d4.A0N;
                                        c6fy2.A02 = c6d4.A0B;
                                        if (zA03) {
                                            c6fy2.A01(AM5.A00, new C9IL(0, c6d4.A0C, c6d4.A0A));
                                        }
                                        c6fy2.A03("header");
                                        builder2.add((Object) new C6Fb(c6fy2));
                                    }
                                }
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        ImmutableList immutableListBuild3 = builder2.build();
                        this.A01 = arrayList;
                        this.A00 = c5o7.A07;
                        try {
                            InterfaceC163237k7 interfaceC163237k72 = this.A08;
                            C24750yX.A0F(immutableListBuild3);
                            C130386Bn c130386BnA00 = AbstractC130346Bj.A00(c112265Nr, capabilitiesA00, c5w0A06, interfaceC163237k72.Ciy(immutableListBuild3), immutableListA082, immutableListBuild2, this.A09, z3);
                            C02M.A00(897845531);
                            return c130386BnA00;
                        } catch (Throwable th2) {
                            th = th2;
                            i = -501788050;
                        }
                    }
                };
                final Set setSingleton = Collections.singleton(c67p);
                C24750yX.A0C(setSingleton);
                return new HOV(fbUserSession2, hov, setSingleton) { // from class: X.6B1
                    public final HOV A00;
                    public final Set A01;
                    public final FbUserSession A02;

                    {
                        this.A02 = fbUserSession2;
                        this.A00 = hov;
                        this.A01 = setSingleton;
                    }

                    @Override // p000X.HOV
                    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                        C112415Ol c112415Ol;
                        InterfaceC165077nI interfaceC165077nI;
                        C112255Nq c112255Nq = (C112255Nq) obj;
                        C24750yX.A0G(c112255Nq, 0);
                        Set<C67P> set = this.A01;
                        for (C67P c67p2 : set) {
                            ThreadKey threadKey2 = c67p2.A02;
                            int iHashCode = threadKey2.A0z().hashCode();
                            C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
                            if (c5o7 != null && (c112415Ol = c5o7.A06) != null && (interfaceC165077nI = c112415Ol.A04) != null) {
                                interfaceC165077nI.getCount();
                            }
                            C25W.A01(null, new MessageListAdaptStart(iHashCode));
                            C67R c67r = c67p2.A00;
                            ThreadKey threadKey3 = c67r.A03;
                            C67R.A00(c67r, "MAILBOX_MESSAGE_LIST_ADAPT_START", threadKey3.A0z().hashCode(), ((C112185Nj) c67r.A02.A00.get()).A00(threadKey3));
                            C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptStart(threadKey2, c5o7 != null ? c5o7.A0A : null));
                        }
                        Object objA4k = this.A00.A4k(c112255Nq, null);
                        for (C67P c67p3 : set) {
                            ThreadKey threadKey4 = c67p3.A02;
                            C25W.A01(null, new MessageListAdaptEnd(threadKey4.A0z().hashCode()));
                            C67R c67r2 = c67p3.A00;
                            ThreadKey threadKey5 = c67r2.A03;
                            C67R.A00(c67r2, "MAILBOX_MESSAGE_LIST_ADAPT_END", threadKey5.A0z().hashCode(), ((C112185Nj) c67r2.A02.A00.get()).A00(threadKey5));
                            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                            C5O7 c5o72 = (C5O7) c112255Nq.A00.A04;
                            interfaceC875945wA00.Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptEnd(threadKey4, c5o72 != null ? c5o72.A0A : null));
                        }
                        return objA4k;
                    }
                };
            }
            C133816Qg c133816Qg2 = C133816Qg.A00;
            C67X c67x2 = new C67X(true);
            C133826Qh c133826Qh2 = C133826Qh.A00;
            C133836Qi c133836Qi2 = C133836Qi.A00;
            C67T c67t9 = new C67T(fbUserSession2) { // from class: X.6Qj
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
                @Override // p000X.C67T
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    Uri uriA03;
                    WaveformData waveformDataA00;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    if (C6DK.A02(interfaceC165077nI, i) && c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 5 && (uriA03 = AbstractC93754aD.A0f().A03(c6dj, 0)) != null) {
                            C130836Dn c130836Dn = new C130836Dn();
                            c130836Dn.A01 = uriA03;
                            c130836Dn.A00 = AbstractC93754aD.A09(ecs.mResultSet.getNullableLong(0, 22));
                            String string = ecs.mResultSet.getString(0, 188);
                            if (string != null) {
                                C272118f.A01(68502);
                                waveformDataA00 = C18N.A1X(C1CO.A03(), 72343170708416140L) ? AbstractC156417Vb.A00(string) : null;
                            }
                            c130836Dn.A02 = waveformDataA00;
                            c130836Dn.A03 = ecs.mResultSet.getBoolean(0, 223);
                            return c130836Dn;
                        }
                    }
                    return null;
                }
            };
            C133856Qk c133856Qk2 = C133856Qk.A00;
            C67T c67t10 = new C67T(fbUserSession2) { // from class: X.6Ql
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p000X.C67T
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    C7AK c7akBFf;
                    String strA0A;
                    Integer numBAD;
                    String string;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                    if (interfaceC113135SiB8u == null || (c7akBFf = interfaceC113135SiB8u.BFf()) == null || (strA0A = c7akBFf.A0A("sticker_id")) == null || (numBAD = interfaceC165077nI.BAD(i)) == null || numBAD.intValue() != 1 || !C6DK.A02(interfaceC165077nI, i)) {
                        return null;
                    }
                    String strBA3 = interfaceC165077nI.BA3(i);
                    if (strBA3 == null) {
                        strBA3 = "not available";
                    }
                    Uri uriA05 = AbstractC93754aD.A0f().A05(interfaceC165077nI, i);
                    if (uriA05 == null || (string = uriA05.toString()) == null) {
                        string = "";
                    }
                    return C6DL.A01(C0RG.A01, strA0A, strBA3, string, string, c6dj != 0 ? AbstractC93744aC.A0o((ECS) c6dj, 0) : null);
                }
            };
            final Context context5 = c67h.A00;
            c67tArr = new C67T[]{c133816Qg2, c67x2, c133826Qh2, c133836Qi2, c67t9, c133856Qk2, c67t10, new C67T(fbUserSession2, context5) { // from class: X.6Qm
                public final C273418w A00 = C273518x.A00(65574);
                public final C273418w A01;
                public final FbUserSession A02;

                {
                    this.A02 = fbUserSession2;
                    this.A01 = C273318u.A01(context5, 67097);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
                @Override // p000X.C67T
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    String strA0l;
                    String string;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C24750yX.A0G(interfaceC21890AcA, 3);
                    if (!interfaceC165077nI.BcD(i)) {
                        return null;
                    }
                    if (c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (C18N.A04(ecs) <= 0 || c6dj.AZp(0) != 7 || (string = ecs.mResultSet.getString(0, 79)) == null || string.length() == 0) {
                            long jBCz = interfaceC165077nI.BCz(i);
                            C273418w.A0G(this.A01);
                            int iA01 = C6D5.A01(interfaceC21890AcA, String.valueOf(jBCz));
                            strA0l = (iA01 == -1 || !((ECS) interfaceC21890AcA).mResultSet.getBoolean(iA01, 27)) ? AbstractC93744aC.A0l(AbstractC93744aC.A06(this.A00), interfaceC165077nI.getName(i), 2132022517) : AbstractC93744aC.A06(this.A00).getString(2132022518);
                            C24750yX.A0F(strA0l);
                        } else {
                            strA0l = AbstractC93734aB.A16(ecs, 0, 79);
                            if (strA0l == null) {
                                throw AnonymousClass001.A0O();
                            }
                        }
                    }
                    C131206Fh c131206Fh = new C131206Fh();
                    C24750yX.A0G(strA0l, 0);
                    c131206Fh.A00 = strA0l;
                    return c131206Fh;
                }
            }, C133886Qn.A00, threadKey2.A18() ? C159537dv.A00 : null, C133896Qo.A01, C133906Qp.A01, new C67T(fbUserSession2) { // from class: X.6Qq
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession2;
                }

                @Override // p000X.C67T
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C272118f.A01(131140);
                    return null;
                }
            }, new C67T(fbUserSession2) { // from class: X.6Qr
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession2;
                }

                @Override // p000X.C67T
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                    C24750yX.A0G(interfaceC165077nI, 1);
                    C6Fg c6FgA00 = C6DT.A00(c6dj, interfaceC165077nI, C134226Rw.A00, i);
                    if (c6FgA00 == null) {
                        return null;
                    }
                    c6FgA00.A01(AM9.A00, C159647e9.A00);
                    return c6FgA00;
                }
            }};
        }
        iterableA1H = AbstractC061004r.A0C(c67tArr);
        final Context context32 = c67h.A00;
        List listA0C22 = AbstractC061004r.A0C(new C67T[]{new C67T(fbUserSession2, context32) { // from class: X.685
            public final Context A00;
            public final FbUserSession A01;
            public final C273418w A03 = C273518x.A00(65574);
            public final C273418w A02 = C273318u.A00(66182);

            {
                this.A00 = context32;
                this.A01 = fbUserSession2;
            }

            @Override // p000X.C67T
            public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                C8Y9 c8y9AYC;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(capabilities, 6);
                C24750yX.A0G(c6d4, 7);
                if (!interfaceC165077nI.BV5(i) || !interfaceC165077nI.BWJ(i)) {
                    return null;
                }
                int iAzB = interfaceC165077nI.AzB(i);
                String strAzS = interfaceC165077nI.AzS(i);
                Integer numAYE = interfaceC165077nI.AYE(i);
                Long lA0b = numAYE != null ? C18O.A0b(numAYE) : null;
                String strAYG = interfaceC165077nI.AYG(i);
                String strAYH = interfaceC165077nI.AYH(i);
                String str = C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta") ? "fb-biz-internal://admin_assignment" : null;
                InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                Long lAYF = interfaceC165077nI.AYF(i);
                if (lAYF == null) {
                    lAYF = null;
                    if (interfaceC113135SiB8u != null && (c8y9AYC = interfaceC113135SiB8u.AYC()) != null) {
                        lAYF = AbstractC93744aC.A0Z("target_id", c8y9AYC.A00);
                    }
                }
                C6FR c6fr = new C6FR();
                String strAYJ = interfaceC165077nI.AYJ(i);
                c6fr.A02 = C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta") ? (strAYJ == null || strAYJ.length() == 0) ? AbstractC93744aC.A06(this.A03).getString(2132019561) : AbstractC93744aC.A0l(AbstractC93744aC.A06(this.A03), strAYJ, 2132019560) : null;
                c6fr.A01 = C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta") ? EnumC130866Dq.A08 : EnumC130866Dq.A03;
                c6fr.A03 = null;
                c6fr.A04 = false;
                C6FT c6ft = (C6FT) C273418w.A0D(this.A02);
                Context context42 = this.A00;
                FbUserSession fbUserSession2 = this.A01;
                C24750yX.A0F(strAzS);
                if (C24750yX.areEqual(strAYH, "business_thread_reassignment_setting_cta")) {
                    strAYG = AbstractC93744aC.A06(this.A03).getString(2132019559);
                }
                c6fr.A00 = c6ft.A01(context42, fbUserSession2, capabilities, lA0b, lAYF, strAzS, strAYG, strAYH, str, iAzB);
                return c6fr;
            }
        }, new C67T(context32, fbUserSession2, threadKey2) { // from class: X.686
            public static final String[] A05 = {"https://www.instagram.com/", "https://www.facebook.com/", "https://fb.me/", "fb://", "fb-biz-internal://"};
            public final Context A00;
            public final FbUserSession A01;
            public final ThreadKey A04;
            public final C273418w A03 = C273518x.A00(65574);
            public final C273418w A02 = C273318u.A00(66182);

            {
                this.A00 = context32;
                this.A01 = fbUserSession2;
                this.A04 = threadKey2;
            }

            /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
            @Override // p000X.C67T
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                String strBIV;
                EnumC130866Dq enumC130866Dq;
                C8Y9 c8y9AYC;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(capabilities, 6);
                C24750yX.A0G(c6d4, 7);
                if (!interfaceC165077nI.BV5(i) || interfaceC165077nI.BWJ(i) || (strBIV = interfaceC165077nI.BIV(i)) == null || strBIV.length() <= 0) {
                    return null;
                }
                Integer numAYD = interfaceC165077nI.AYD(i);
                int iAzB = interfaceC165077nI.AzB(i);
                String strAzS = interfaceC165077nI.AzS(i);
                Integer numAYE = interfaceC165077nI.AYE(i);
                Long lA0b = numAYE != null ? C18O.A0b(numAYE) : null;
                String strAYG = interfaceC165077nI.AYG(i);
                String strAYH = interfaceC165077nI.AYH(i);
                String strAXK = interfaceC165077nI.AXK(i);
                Long lA0Z = null;
                if (strAXK != null && strAXK.length() != 0) {
                    String[] strArr = A05;
                    int i3 = 0;
                    while (!C24750yX.A0W(strArr[i3], 1, strAXK)) {
                        i3++;
                        if (i3 >= 5) {
                            strAXK = null;
                            break;
                        }
                    }
                } else {
                    strAXK = null;
                    break;
                }
                InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                Long lAYF = interfaceC165077nI.AYF(i);
                if (lAYF == null) {
                    if (interfaceC113135SiB8u != null && (c8y9AYC = interfaceC113135SiB8u.AYC()) != null) {
                        lA0Z = AbstractC93744aC.A0Z("target_id", c8y9AYC.A00);
                    }
                    lAYF = lA0Z;
                }
                FbUserSession fbUserSession2 = this.A01;
                boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159629171436822L);
                String str = strAYH == null ? "" : strAYH;
                ThreadKey threadKey2 = this.A04;
                if (str.equals("admin_msg_view_genai_task")) {
                    ((C27834D8r) C272118f.A01(69309)).A02(EnumC26017CNr.ADMIN_TEXT, EnumC26019CNt.ADMIN_MESSAGE, threadKey2, lAYF, lA0b, AbstractC93754aD.A0s(lA0b));
                }
                C6FR c6fr = new C6FR();
                if (iAzB == 2 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325484770712102L) && (strBIV = ((Resources) this.A03.A00.get()).getString(2132022287)) == null) {
                    C24750yX.A0F(strBIV);
                }
                c6fr.A02 = strBIV;
                if (C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_lead") || C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_order")) {
                    enumC130866Dq = EnumC130866Dq.A0B;
                } else if (C24750yX.areEqual(strAYH, "admin_msg_faq_fuzzy_match")) {
                    enumC130866Dq = EnumC130866Dq.A05;
                } else if (C24750yX.areEqual(strAYH, "admin_add_knowledge")) {
                    enumC130866Dq = EnumC130866Dq.A07;
                } else if (C24750yX.areEqual(strAYH, "admin_msg_change_thread_limit_sharing_permission")) {
                    enumC130866Dq = EnumC130866Dq.A0K;
                } else if (numAYD != null && numAYD.intValue() == 15) {
                    enumC130866Dq = EnumC130866Dq.A04;
                } else if (iAzB == 2) {
                    enumC130866Dq = EnumC130866Dq.A0D;
                } else if (iAzB == 13) {
                    enumC130866Dq = EnumC130866Dq.A0A;
                } else if (iAzB == 34) {
                    enumC130866Dq = EnumC130866Dq.A0J;
                } else if (iAzB == 46) {
                    enumC130866Dq = EnumC130866Dq.A0O;
                } else if (iAzB == 51) {
                    enumC130866Dq = EnumC130866Dq.A0I;
                } else if (iAzB == 54) {
                    enumC130866Dq = EnumC130866Dq.A0P;
                } else if (iAzB != 57) {
                    if (iAzB == 26) {
                        enumC130866Dq = EnumC130866Dq.A0G;
                    } else if (iAzB == 27 || iAzB == 31) {
                        enumC130866Dq = EnumC130866Dq.A0C;
                    } else if (iAzB != 32) {
                        switch (iAzB) {
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                enumC130866Dq = EnumC130866Dq.A0E;
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                enumC130866Dq = EnumC130866Dq.A0F;
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                enumC130866Dq = EnumC130866Dq.A0L;
                                break;
                            default:
                                enumC130866Dq = EnumC130866Dq.A03;
                                break;
                        }
                    } else {
                        enumC130866Dq = EnumC130866Dq.A06;
                    }
                }
                c6fr.A01 = enumC130866Dq;
                c6fr.A03 = (iAzB == 2 && zAc43) ? AbstractC93744aC.A06(this.A03).getString(2132022289) : null;
                c6fr.A04 = iAzB != 2 ? iAzB == 26 : zAc43;
                C6FT c6ft = (C6FT) this.A02.A00.get();
                Context context42 = this.A00;
                if (strAzS == null) {
                    C24750yX.A0F(strAzS);
                }
                c6fr.A00 = c6ft.A01(context42, fbUserSession2, capabilities, lA0b, lAYF, strAzS, strAYG, strAYH, strAXK, iAzB);
                return c6fr;
            }
        }, AnonymousClass687.A00, AnonymousClass688.A01});
        ImmutableList.Builder builder2 = ImmutableList.builder();
        builder2.add((Object[]) new C67T[]{new C67T(fbUserSession2) { // from class: X.689
            public final FbUserSession A00;
            public final C273418w A01 = C273318u.A00(69242);

            {
                this.A00 = fbUserSession2;
            }

            @Override // p000X.C67T
            public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                String strBIV;
                C24750yX.A0G(interfaceC165077nI, 1);
                if (interfaceC165077nI.BZy(i) && interfaceC165077nI.AzC(i) == -2) {
                    final FbUserSession fbUserSession2 = this.A00;
                    if (C18N.A1X(C1CO.A08(), 36323801143399083L) && (strBIV = interfaceC165077nI.BIV(i)) != null) {
                        C131206Fh c131206Fh = new C131206Fh();
                        C130946Dy c130946Dy = C130946Dy.A00;
                        final C157167Yp c157167Yp = (C157167Yp) C273418w.A0D(this.A01);
                        C24750yX.A0C(interfaceC165077nI.AzS(i));
                        SpannableString spannableString = c157167Yp.A00;
                        if (spannableString == null || !C24750yX.areEqual(((HT1) C273418w.A0D(c157167Yp.A02)).A00.getConfiguration().locale, c157167Yp.A01)) {
                            C0M4 c0m42 = c157167Yp.A02.A00;
                            final String strA0k = AbstractC93744aC.A0k((Resources) c0m42.get(), 2132021482);
                            String strA0b = AbstractC10760Rg.A0b(strBIV, strA0k, ' ');
                            c157167Yp.A01 = ((HT1) c0m42.get()).A00.getConfiguration().locale;
                            int iA08 = AbstractC18130li.A08(strA0b, strA0k, 0, false);
                            if (iA08 <= -1) {
                                throw AnonymousClass001.A0P("Could not find learn more CTA in String");
                            }
                            spannableString = new SpannableString(strA0b);
                            C99o c99o = new C99o(strA0k) { // from class: X.9W9
                                @Override // p000X.C99o, android.text.style.URLSpan, android.text.style.ClickableSpan
                                public void onClick(View view) {
                                    C24750yX.A0G(view, 0);
                                    super.onClick(view);
                                    FbUserSession fbUserSession3 = fbUserSession2;
                                    Context context42 = view.getContext();
                                    C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                                    C24750yX.A0F(context42);
                                    c187228rQA0c.A04(context42, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/2751245661706174?ref=learn_more"), fbUserSession3, EnumC93794aH.A0F);
                                }
                            };
                            c99o.A03 = false;
                            spannableString.setSpan(c99o, iA08, strA0k.length() + iA08, 17);
                            c157167Yp.A00 = spannableString;
                        }
                        c131206Fh.A01(c130946Dy, new C130956Dz(spannableString));
                        return c131206Fh;
                    }
                }
                return null;
            }
        }, new C67T(fbUserSession2, context32) { // from class: X.68A
            public final Context A00;
            public final FbUserSession A01;

            {
                this.A00 = context32;
                this.A01 = fbUserSession2;
            }

            @Override // p000X.C67T
            public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                C24750yX.A0G(interfaceC165077nI, 1);
                if (!interfaceC165077nI.BZy(i) || interfaceC165077nI.AzB(i) != 15) {
                    return null;
                }
                C157117Yd c157117Yd = (C157117Yd) AbstractC272018e.A05(163874);
                String strAzS = interfaceC165077nI.AzS(i);
                C24750yX.A0F(strAzS);
                C24750yX.A0G(strAzS, 0);
                c157117Yd.A01 = strAzS;
                c157117Yd.A02 = interfaceC165077nI.BIV(i);
                C131206Fh c131206Fh = new C131206Fh();
                C130946Dy c130946Dy = C130946Dy.A00;
                Context context42 = this.A00;
                FbUserSession fbUserSession2 = this.A01;
                SpannableStringBuilder spannableStringBuilder = c157117Yd.A00;
                if (spannableStringBuilder == null) {
                    C32772FbK c32772FbK = (C32772FbK) AbstractC272018e.A07(context42, 98488);
                    String str = c157117Yd.A01;
                    String str2 = c157117Yd.A02;
                    String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(c32772FbK.A02), 2132021312);
                    String strA00 = C18M.A00(28);
                    if (AbstractC18130li.A08(AbstractC10760Rg.A0k(str2, System.getProperty(strA00), strA0k), strA0k, 0, false) <= -1) {
                        throw AnonymousClass001.A0P("Could not find update CTA in String");
                    }
                    if (str.length() == 0 || str2 == null || str2.length() == 0) {
                        spannableStringBuilder = new SpannableStringBuilder(AbstractC93744aC.A0l(AbstractC93744aC.A06(c32772FbK.A02), "", 2132021070));
                    } else {
                        spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) AbstractC93744aC.A0l(AbstractC93744aC.A06(c32772FbK.A02), "", 2132021070));
                        spannableStringBuilder.append((CharSequence) System.getProperty(strA00));
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) strA0k);
                        FG8 fg8 = new FG8(fbUserSession2, c32772FbK, strA0k, str);
                        fg8.A03 = false;
                        Typeface typeface = Typeface.DEFAULT;
                        C24750yX.A0D(typeface);
                        ((C99o) fg8).A01 = typeface;
                        spannableStringBuilder.setSpan(fg8, 0, spannableStringBuilder.length(), 18);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), 0, length, 18);
                    }
                    c157117Yd.A00 = spannableStringBuilder;
                }
                c131206Fh.A01(c130946Dy, new C130956Dz(spannableStringBuilder));
                return c131206Fh;
            }
        }, C68B.A00, new C67T(fbUserSession2) { // from class: X.68C
            public final FbUserSession A00;
            public final C273418w A01 = C273318u.A00(99724);

            {
                this.A00 = fbUserSession2;
            }

            @Override // p000X.C67T
            public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
                C24750yX.A0G(interfaceC165077nI, 1);
                int iAzI = interfaceC165077nI.AzI(i);
                if (((iAzI & 1) != 1 || (iAzI & 3) == 3 || C18N.A1X(C1CO.A08(), 36323023753596645L)) && !(interfaceC165077nI.BcE(i) && C6DK.A02(interfaceC165077nI, i))) {
                    return null;
                }
                C131206Fh c131206Fh = new C131206Fh();
                C130946Dy c130946Dy = C130946Dy.A00;
                C34097G4y c34097G4y = (C34097G4y) C273418w.A0D(this.A01);
                SpannableString spannableString = c34097G4y.A00;
                if (spannableString == null || !C24750yX.areEqual(((HT1) C273418w.A0D(c34097G4y.A04)).A00.getConfiguration().locale, c34097G4y.A01)) {
                    String strA00 = AbstractC65092x8.A00(c34097G4y.A02, (C02P) C273418w.A0D(c34097G4y.A06), (C45661za) C273418w.A0D(c34097G4y.A03));
                    C24750yX.A0C(strA00);
                    C0M4 c0m42 = c34097G4y.A04.A00;
                    String strA0l = AbstractC93744aC.A0l((Resources) c0m42.get(), strA00, 2132034970);
                    C24750yX.A0C(strA0l);
                    String string = ((Resources) c0m42.get()).getString(2132034952, strA00, strA0l);
                    C24750yX.A0C(string);
                    c34097G4y.A01 = ((HT1) c0m42.get()).A00.getConfiguration().locale;
                    int iA08 = AbstractC18130li.A08(string, strA0l, 0, false);
                    if (iA08 <= -1) {
                        throw AnonymousClass001.A0P("Could not find update CTA in String");
                    }
                    spannableString = new SpannableString(string);
                    FG7 fg7 = new FG7(c34097G4y, strA0l);
                    fg7.A03 = false;
                    spannableString.setSpan(fg7, iA08, strA0l.length() + iA08, 17);
                    c34097G4y.A00 = spannableString;
                }
                c131206Fh.A01(c130946Dy, new C130956Dz(spannableString));
                return c131206Fh;
            }
        }, ((MobileConfigUnsafeContext) C67H.A00(c67h)).Ac4(36325493360450094L) ? null : C21408ALo.A00});
        builder2.addAll(iterableA1H);
        builder2.addAll(listA0C22);
        final ImmutableList immutableListBuild2 = builder2.build();
        C24750yX.A0C(immutableListBuild2);
        C273318u.A06(interfaceC76673fl, 69024);
        Context context42 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C09H c09hA1O2 = AbstractC16950jO.A1O();
        zA1J = threadKey2.A1J();
        if (zA1J) {
        }
        if (threadKey2.A1P()) {
        }
        zA13 = threadKey2.A13();
        if (zA13) {
        }
        zA0q = ThreadKey.A0q(threadKey2);
        if (zA0q) {
        }
        final List c09hA1P2 = AbstractC16950jO.A1P(c09hA1O2);
        InterfaceC163157jz interfaceC163157jz2 = new InterfaceC163157jz(c09hA1P2) { // from class: X.68E
            public final List A00;

            {
                this.A00 = c09hA1P2;
            }

            @Override // p000X.InterfaceC163157jz
            public List Cj5(Context context52, InterfaceC21890AcA interfaceC21890AcA, C6D4 c6d4, List list) {
                C24750yX.A0G(list, 3);
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    list = ((InterfaceC163157jz) it.next()).Cj5(context52, interfaceC21890AcA, c6d4, list);
                }
                return list;
            }
        };
        if (((C34331dm) c67h.A02.A00.get()).A03(fbUserSession2, 48)) {
        }
        final C68F c68f2 = new C68F(context42, fbUserSession2, interfaceC163157jz2, z, !((C1YA) c67h.A06.A00.get()).A00());
        byte b3 = 0;
        if (!zA15) {
        }
        C68G[] c68gArr32 = new C68G[36];
        C69L c69l2 = C69L.A00;
        C273318u.A06(interfaceC76673fl, 148158);
        final InterfaceC163117jv interfaceC163117jv102 = c67h.A0I;
        C68G c68g322 = new C68G(context32, fbUserSession2, threadKey2, interfaceC163117jv102) { // from class: X.69O
            public final Context A00;
            public final FbUserSession A01;
            public final C273418w A02;
            public final InterfaceC163117jv A03;
            public final ThreadKey A04;
            public final InterfaceC21907AcR A05;

            {
                C24750yX.A0G(interfaceC163117jv102, 4);
                this.A04 = threadKey2;
                this.A00 = context32;
                this.A01 = fbUserSession2;
                this.A03 = interfaceC163117jv102;
                this.A05 = C69P.A00;
                this.A02 = C273518x.A00(284);
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A05;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x009a  */
            @Override // p000X.C68G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                Reactor reactor;
                Object next;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(interfaceC161537hH, 4);
                C24750yX.A0G(interfaceC163177k1, 5);
                C24750yX.A0G(c6d4, 6);
                ECS ecs = (ECS) this.A03.AWM(interfaceC165077nI, i);
                if (ecs == null || ecs.mResultSet.getCount() <= 0) {
                    return null;
                }
                C131236Fl c131236Fl = new C131236Fl();
                int count = ecs.mResultSet.getCount();
                boolean z3 = false;
                Long nullableLong = null;
                for (int i2 = 0; i2 < count; i2++) {
                    String string = ecs.mResultSet.getString(i2, 3);
                    C24750yX.A0F(string);
                    if (string.length() > 0) {
                        int integer = ecs.mResultSet.getInteger(i2, 4);
                        String strValueOf = String.valueOf(ecs.mResultSet.getLong(i2, 0));
                        if (!ecs.mResultSet.getBoolean(i2, 11)) {
                            FbUserSession fbUserSession2 = this.A01;
                            if (!C24750yX.areEqual(strValueOf, ((FbUserSessionImpl) fbUserSession2).A02)) {
                                C273318u.A05(this.A00, 66200);
                                String str = C1CL.A02(fbUserSession2).mUserId;
                                C24750yX.A0C(str);
                                boolean z4 = C24750yX.areEqual(strValueOf, str);
                                Integer[] numArrA00 = C0RG.A00(4);
                                Reaction reaction = new Reaction(string, (integer < 0 || integer >= numArrA00.length) ? C0RG.A00 : numArrA00[integer]);
                                String string2 = ecs.mResultSet.getString(i2, 7);
                                if (string2 == null) {
                                    string2 = "";
                                }
                                String strA04 = ((C0C9) this.A02.A00.get()).A04(ecs.mResultSet.getNullableLong(i2, 10), ecs.mResultSet.getString(i2, 8), ecs.mResultSet.getString(i2, 9), false);
                                c131236Fl.A02(reaction, new Reactor(string2, strValueOf, strA04 != null ? strA04 : "", z4));
                                if (z4) {
                                    nullableLong = ecs.mResultSet.getNullableLong(i2, 12);
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
                ImmutableMultimap immutableMultimapA00 = c131236Fl.A00();
                C24750yX.A0F(immutableMultimapA00);
                C24750yX.A0G(immutableMultimapA00, 0);
                ImmutableCollection immutableCollectionAS3 = immutableMultimapA00.AS3();
                C24750yX.A0C(immutableCollectionAS3);
                Map.Entry entry = (Map.Entry) AbstractC12100Xa.A0O(immutableCollectionAS3);
                if (entry != null && (reactor = (Reactor) entry.getValue()) != null && !reactor.A03) {
                    ImmutableCollection immutableCollectionAS32 = immutableMultimapA00.AS3();
                    C24750yX.A0C(immutableCollectionAS32);
                    Iterator<E> it = immutableCollectionAS32.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        Map.Entry entry2 = (Map.Entry) next;
                        if (entry2 == null) {
                            C24750yX.A0F(entry2);
                        }
                        if (((Reactor) entry2.getValue()).A03) {
                            break;
                        }
                    }
                    Map.Entry entry3 = (Map.Entry) next;
                    if (entry3 != null) {
                        C131236Fl c131236Fl2 = new C131236Fl();
                        c131236Fl2.A02(entry3.getKey(), entry3.getValue());
                        ImmutableCollection<Map.Entry> immutableCollectionAS33 = immutableMultimapA00.AS3();
                        C24750yX.A0C(immutableCollectionAS33);
                        for (Map.Entry entry4 : immutableCollectionAS33) {
                            if (entry4 == null) {
                                C24750yX.A0F(entry4);
                            }
                            Object key = entry4.getKey();
                            Reactor reactor2 = (Reactor) entry4.getValue();
                            if (!reactor2.A03) {
                                c131236Fl2.A02(key, reactor2);
                            }
                        }
                        immutableMultimapA00 = c131236Fl2.A00();
                        C24750yX.A0C(immutableMultimapA00);
                    }
                }
                return new C6EP(immutableMultimapA00, nullableLong, z3);
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return 18;
            }
        };
        final boolean zA162 = threadKey2.A16();
        final C69Q c69q2 = new C69Q(fbUserSession2, context32);
        final InterfaceC163117jv interfaceC163117jv112 = c67h.A0K;
        if (zA15) {
        }
        InterfaceC163167k0[] interfaceC163167k0ArrA0322 = C67H.A03(fbUserSession2, threadKey2, c67h);
        final InterfaceC163167k0[] interfaceC163167k0Arr22 = (InterfaceC163167k0[]) Arrays.copyOf(interfaceC163167k0ArrA0322, interfaceC163167k0ArrA0322.length);
        C68G c68g332 = new C68G(context32, fbUserSession2, interfaceC163117jv112, c69q2, listA0C, interfaceC163167k0Arr22, zA162) { // from class: X.69Y
            public final Context A00;
            public final InterfaceC163117jv A01;
            public final C69Z A02;
            public final C1297769c A03;
            public final C1297569a A04;
            public final C1297969e A05;
            public final List A06;
            public final List A07;
            public final boolean A08;
            public final FbUserSession A09;
            public final InterfaceC21907AcR A0A;

            {
                C24750yX.A0G(interfaceC163117jv112, 5);
                C24750yX.A0G(interfaceC163167k0Arr22, 7);
                this.A09 = fbUserSession2;
                this.A00 = context32;
                this.A08 = zA162;
                this.A01 = interfaceC163117jv112;
                this.A07 = listA0C;
                this.A06 = AbstractC16250gj.A1H(Arrays.copyOf(interfaceC163167k0Arr22, interfaceC163167k0Arr22.length));
                this.A02 = new C69Z(context32);
                C1297569a c1297569a = new C1297569a(c69q2);
                this.A04 = c1297569a;
                this.A03 = new C1297769c(context32, c1297569a);
                this.A05 = C1297969e.A00;
                this.A0A = C1298169g.A00;
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A0A;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
            @Override // p000X.C68G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                Iterator it;
                Long lB9w;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(interfaceC161537hH, 4);
                C24750yX.A0G(interfaceC163177k1, 5);
                C24750yX.A0G(c6d4, 6);
                Integer numBAD = interfaceC165077nI.BAD(i);
                if (numBAD == null || numBAD.intValue() != 1) {
                    String strBA6 = interfaceC165077nI.BA6(i);
                    if (strBA6 == null) {
                        String name = interfaceC165077nI.getName(i);
                        if (!this.A08 || name == null || name.length() == 0 || (strBA6 = C18O.A0f(this.A00, name, 2132032884)) == null) {
                            return null;
                        }
                        if (interfaceC165077nI.BA8(i) != null && interfaceC165077nI.BAB(i) != null) {
                            C6DJ c6dj22 = (C6DJ) this.A01.AWM(interfaceC165077nI, i);
                            it = this.A06.iterator();
                            while (it.hasNext()) {
                                AbstractC187598s8 abstractC187598s8A4n = ((InterfaceC163167k0) it.next()).A4n(c186328po, c6dj22, interfaceC165077nI, c6d4, i);
                                if (abstractC187598s8A4n != null) {
                                    C1297769c c1297769c = this.A03;
                                    C186288pk c186288pkB0E = c1297769c.B0E(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, i);
                                    Integer numBAA = interfaceC165077nI.BAA(i);
                                    C9IK c9ik = null;
                                    if (numBAA != null && numBAA.intValue() == 16 && (lB9w = interfaceC165077nI.B9w(i)) != null) {
                                        c9ik = new C9IK(lB9w.longValue(), 1);
                                    }
                                    this.A02.A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, abstractC187598s8A4n, i, c6d4.A01);
                                    C1297569a c1297569a = this.A04;
                                    abstractC187598s8A4n.A01(c1297569a.A00, c1297569a.A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, i));
                                    abstractC187598s8A4n.A01(C6A9.A01, C6A9.A00(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, i));
                                    if (c186288pkB0E != null) {
                                        abstractC187598s8A4n.A01(c1297769c.A00, c186288pkB0E);
                                    }
                                    if (c9ik != null) {
                                        abstractC187598s8A4n.A01(C1297969e.A01, c9ik);
                                    }
                                    for (InterfaceC164027lS interfaceC164027lS : this.A07) {
                                        InterfaceC118405he interfaceC118405heB0C = interfaceC164027lS.B0C(c6dj22);
                                        if (interfaceC118405heB0C != null) {
                                            abstractC187598s8A4n.A01(interfaceC164027lS.Auz(), interfaceC118405heB0C);
                                        }
                                    }
                                    return new C186408pw(abstractC187598s8A4n.A00(), strBA6);
                                }
                            }
                        }
                    } else if (interfaceC165077nI.BA8(i) != null) {
                        C6DJ c6dj222 = (C6DJ) this.A01.AWM(interfaceC165077nI, i);
                        it = this.A06.iterator();
                        while (it.hasNext()) {
                        }
                    }
                }
                return null;
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C1298269h c1298269h2 = C1298269h.A00;
        C1298469j c1298469j2 = C1298469j.A00;
        if (!zA15) {
        }
        C68G c68g342 = new C68G(context32, fbUserSession2, threadKey2, interfaceC164387m5) { // from class: X.69m
            public final FbUserSession A00;
            public final C273418w A01;
            public final ThreadKey A02;
            public final InterfaceC164387m5 A03;
            public final InterfaceC21907AcR A04 = C1298869n.A00;

            {
                this.A00 = fbUserSession2;
                this.A02 = threadKey2;
                this.A03 = interfaceC164387m5;
                this.A01 = C273318u.A01(context32, 67097);
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A04;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:51:0x012a  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0159  */
            @Override // p000X.C68G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                String strAyt;
                String strAys;
                String strAyv;
                C134256Rz c134256Rz;
                String strA0A;
                ECS ecs;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(interfaceC161537hH, 4);
                C24750yX.A0G(interfaceC163177k1, 5);
                C24750yX.A0G(c6d4, 6);
                String strAyr = interfaceC165077nI.Ayr(i);
                if (strAyr == null || AbstractC18130li.A0Q(strAyr) || (strAyt = interfaceC165077nI.Ayt(i)) == null || AbstractC18130li.A0Q(strAyt) || (strAys = interfaceC165077nI.Ays(i)) == null || AbstractC18130li.A0Q(strAys) || (strAyv = interfaceC165077nI.Ayv(i)) == null || AbstractC18130li.A0Q(strAyv)) {
                    return null;
                }
                int i2 = 0;
                List listA0w = C18O.A0w(strAyt, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                List listA0w2 = C18O.A0w(strAyr, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                List listA0w3 = C18O.A0w(strAys, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                List listA0w4 = C18O.A0w(strAyv, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                if (listA0w.size() != listA0w2.size() || listA0w3.size() != listA0w2.size() || listA0w4.size() != listA0w2.size()) {
                    return null;
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                Iterator it = listA0w2.iterator();
                while (it.hasNext()) {
                    int i3 = i2 + 1;
                    String strA0h = AnonymousClass001.A0h(it);
                    Integer numA0e = AbstractC18180ln.A0e(AbstractC93744aC.A0r(C18N.A0w(listA0w3, i2)));
                    if (numA0e != null) {
                        int iIntValue = numA0e.intValue();
                        Integer numA0e2 = AbstractC18180ln.A0e(AbstractC93744aC.A0r(C18N.A0w(listA0w, i2)));
                        if (numA0e2 != null) {
                            int iIntValue2 = numA0e2.intValue();
                            String strA0r = AbstractC93744aC.A0r(C18N.A0w(listA0w4, i2));
                            InterfaceC164387m5 interfaceC164387m52 = this.A03;
                            EnumC134246Ry enumC134246RyAyu = interfaceC164387m52.Ayu(strA0r);
                            if (enumC134246RyAyu != null) {
                                if (enumC134246RyAyu == EnumC134246Ry.A07) {
                                    ThreadKey threadKey2 = this.A02;
                                    if (threadKey2.A1S() || threadKey2.A11() || threadKey2.A14()) {
                                        String strA0r2 = AbstractC93744aC.A0r(strA0h);
                                        int iBD1 = interfaceC164387m52.BD1(interfaceC21890AcA, strA0r2);
                                        if (iBD1 == -1) {
                                            iBD1 = interfaceC164387m52.BD0(interfaceC161537hH, strA0r2);
                                            if (iBD1 != -1) {
                                                ecs = (ECS) interfaceC161537hH;
                                                strA0A = AbstractC93734aB.A16(ecs, iBD1, 1);
                                                if (strA0A == null) {
                                                    strA0A = "";
                                                }
                                            }
                                        } else {
                                            strA0A = ((C6D5) C273418w.A0D(this.A01)).A0A(interfaceC21890AcA, iBD1, C5OR.A00(threadKey2));
                                            ecs = (ECS) interfaceC21890AcA;
                                        }
                                        String strA16 = AbstractC93734aB.A16(ecs, iBD1, 0);
                                        c134256Rz = new C134256Rz();
                                        c134256Rz.A04 = strA16;
                                        c134256Rz.A03 = strA0A;
                                        C2N6.A07(strA0A, "displayName");
                                        c134256Rz.A02 = enumC134246RyAyu;
                                        if (!c134256Rz.A05.contains("mentionType")) {
                                            HashSet hashSetA0y = C18N.A0y(c134256Rz.A05);
                                            c134256Rz.A05 = hashSetA0y;
                                            hashSetA0y.add("mentionType");
                                        }
                                        c134256Rz.A00 = iIntValue;
                                        c134256Rz.A01 = iIntValue2;
                                        builderA0x.add((Object) new TextMentionRange(c134256Rz));
                                    } else if (enumC134246RyAyu == EnumC134246Ry.A09 || enumC134246RyAyu == EnumC134246Ry.A08 || enumC134246RyAyu == EnumC134246Ry.A02 || enumC134246RyAyu.A00()) {
                                        c134256Rz = new C134256Rz();
                                        c134256Rz.A02 = enumC134246RyAyu;
                                        if (!c134256Rz.A05.contains("mentionType")) {
                                        }
                                        c134256Rz.A00 = iIntValue;
                                        c134256Rz.A01 = iIntValue2;
                                        builderA0x.add((Object) new TextMentionRange(c134256Rz));
                                    }
                                }
                            }
                        }
                    }
                    i2 = i3;
                }
                ImmutableList immutableListBuild22 = builderA0x.build();
                if (immutableListBuild22.isEmpty()) {
                    return null;
                }
                ImmutableList.m410of();
                return new C6S1(immutableListBuild22);
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C1298969o c1298969o2 = new C1298969o(context32);
        C1299169q c1299169q2 = C1299169q.A00;
        C68G c68g352 = new C68G(fbUserSession2, context32) { // from class: X.69s
            public final FbUserSession A00;
            public final C273418w A01;
            public final InterfaceC21907AcR A02 = C1299469t.A00;

            {
                this.A00 = fbUserSession2;
                this.A01 = C273318u.A01(context32, 67097);
            }

            public static final PSIQueryPlan A00(C7FP c7fp) {
                AbstractC187648sH abstractC187648sHA02;
                if (c7fp == null || (abstractC187648sHA02 = c7fp.A02(C7FO.class, "psi_query_plan")) == null) {
                    return null;
                }
                C153417Fg c153417Fg = new C153417Fg(abstractC187648sHA02.A00);
                List listA04 = c153417Fg.A04("conversations");
                if (listA04 == null) {
                    listA04 = C17700kr.A00;
                }
                List listA042 = c153417Fg.A04("queries");
                if (listA042 == null) {
                    listA042 = C17700kr.A00;
                }
                JSONObject jSONObject = c153417Fg.A00;
                Long lA0Z = jSONObject.isNull("timeStartMs") ^ true ? AbstractC93744aC.A0Z("timeStartMs", jSONObject) : null;
                Long lA0Z2 = jSONObject.isNull("timeEndMs") ^ true ? AbstractC93744aC.A0Z("timeEndMs", jSONObject) : null;
                Integer numA01 = A01("maxRelevant", jSONObject);
                Integer numA012 = A01("maxRelevantPerQuery", jSONObject);
                Integer numA013 = A01("minRelevantPerQuery", jSONObject);
                Double dValueOf = jSONObject.isNull("distanceThreshold") ^ true ? Double.valueOf(jSONObject.optDouble("distanceThreshold")) : null;
                Integer numA014 = A01("contextWindowAbove", jSONObject);
                Integer numA015 = A01("contextWindowBelow", jSONObject);
                Integer numA016 = A01("includeLastNMessages", jSONObject);
                Integer numA0X = jSONObject.isNull("maxTotal") ^ true ? AbstractC93744aC.A0X("maxTotal", jSONObject) : null;
                String strA0A = c153417Fg.A0A("queryType");
                if (strA0A == null) {
                    strA0A = "";
                }
                C18P.A1I(listA04, listA042);
                PSIQueryPlan pSIQueryPlan = new PSIQueryPlan();
                pSIQueryPlan.A0B = listA04;
                pSIQueryPlan.A0C = listA042;
                pSIQueryPlan.A09 = lA0Z;
                pSIQueryPlan.A08 = lA0Z2;
                pSIQueryPlan.A04 = numA01;
                pSIQueryPlan.A05 = numA012;
                pSIQueryPlan.A07 = numA013;
                pSIQueryPlan.A00 = dValueOf;
                pSIQueryPlan.A01 = numA014;
                pSIQueryPlan.A02 = numA015;
                pSIQueryPlan.A03 = numA016;
                pSIQueryPlan.A06 = numA0X;
                pSIQueryPlan.A0A = strA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return pSIQueryPlan;
            }

            public static Integer A01(String str, JSONObject jSONObject) {
                if (!jSONObject.isNull(str)) {
                    return Integer.valueOf(jSONObject.optInt(str));
                }
                return null;
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A02;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01e2  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01f3  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x021a A[PHI: r25
              0x021a: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v6 java.lang.String) binds: [B:81:0x0217, B:72:0x01e0] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:86:0x021f A[PHI: r15 r25
              0x021f: PHI (r15v1 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v4 java.lang.Integer) binds: [B:84:0x021c, B:75:0x01f1] A[DONT_GENERATE, DONT_INLINE]
              0x021f: PHI (r25v2 java.lang.String) = (r25v1 java.lang.String), (r25v5 java.lang.String) binds: [B:84:0x021c, B:75:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // p000X.C68G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                String string;
                ImmutableList immutableListA04;
                String strA0A;
                String strA0A2;
                String strA0A3;
                String strA0A4;
                EnumC198319Ym enumC198319Ym;
                Long lA0Z;
                EnumC142706lu enumC142706lu;
                String strA0A5;
                boolean z3;
                ArrayList arrayListA1R;
                String strA0c;
                Integer numA0X;
                Integer numA0X2;
                JSONObject jSONObject;
                JSONObject jSONObject2;
                AbstractC187648sH abstractC187648sHA02;
                ImmutableList immutableListA06;
                Iterator<E> it;
                String string2;
                Object next;
                Long nullableLong;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(interfaceC161537hH, 4);
                C24750yX.A0G(interfaceC163177k1, 5);
                C24750yX.A0G(c6d4, 6);
                InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                String strA0A6 = null;
                C7FP c7fpAYP = interfaceC113135SiB8u != null ? interfaceC113135SiB8u.AYP() : null;
                int iAzp = interfaceC165077nI.Azp(i);
                Integer num = (Integer.valueOf(iAzp) == null || iAzp == 0 || iAzp != 1) ? C0RG.A00 : C0RG.A01;
                String strAcG = interfaceC165077nI.AcG(i);
                if (strAcG == null && c7fpAYP == null && num == C0RG.A00) {
                    return null;
                }
                String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
                C273418w.A0G(this.A01);
                int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
                if (iA01 >= 0) {
                    ECS ecs = (ECS) interfaceC21890AcA;
                    string = (iA01 >= C18N.A04(ecs) || (nullableLong = ecs.mResultSet.getNullableLong(iA01, 73)) == null) ? null : nullableLong.toString();
                } else {
                    string = null;
                }
                if (c7fpAYP != null) {
                    immutableListA04 = c7fpAYP.A04("bot_response_additional_message_otids");
                    strA0A = c7fpAYP.A0A("bot_invocation_message_id");
                    strA0A2 = c7fpAYP.A0A("bot_invocation_message_otid");
                    strA0A3 = c7fpAYP.A0A("bot_invocation_logging_id");
                    strA0A4 = c7fpAYP.A0A("bot_invocation_sender_id");
                    enumC198319Ym = (EnumC198319Ym) c7fpAYP.A09("bot_subscription_product_type", EnumC198319Ym.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    lA0Z = AbstractC93744aC.A0Z("bot_subscription_id", c7fpAYP.A00);
                    enumC142706lu = (EnumC142706lu) c7fpAYP.A09(AbstractC165597oP.A00(429), EnumC142706lu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                } else {
                    immutableListA04 = null;
                    strA0A = null;
                    strA0A2 = null;
                    strA0A3 = null;
                    strA0A4 = null;
                    enumC198319Ym = null;
                    lA0Z = null;
                    enumC142706lu = null;
                }
                EnumC142716lv enumC142716lv = null;
                if (c6dj != 0) {
                    ECS ecs2 = (ECS) c6dj;
                    if (C18N.A04(ecs2) != 0 && c6dj.AZp(0) == 7 && C18N.A1X(C1CO.A08(), 36321052375991440L) && (string2 = ecs2.mResultSet.getString(0, 48)) != null) {
                        Iterator<E> it2 = EnumC142716lv.A00.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            if (AbstractC18130li.A0V(string2, ((EnumC142716lv) next).key, true)) {
                                break;
                            }
                        }
                        enumC142716lv = (EnumC142716lv) next;
                    }
                }
                if (c7fpAYP != null) {
                    strA0A5 = c7fpAYP.A0A("original_prompt_text");
                    if (!c7fpAYP.A00.isNull("is_error")) {
                        z3 = true;
                        if (!c7fpAYP.A0C("is_error")) {
                        }
                    }
                    arrayListA1R = null;
                    if (c7fpAYP != null && (immutableListA06 = c7fpAYP.A06("imagine_media_info", C9DF.class)) != null && !immutableListA06.isEmpty()) {
                        arrayListA1R = AnonymousClass177.A1R(immutableListA06);
                        it = immutableListA06.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectA11 = AbstractC93744aC.A11(it);
                            Long lA0Z2 = AbstractC93744aC.A0Z("imagine_media_id", jSONObjectA11);
                            boolean zOptBoolean = jSONObjectA11.optBoolean("editable", AbstractC93754aD.A1T(jSONObjectA11.optInt("editable"), 1));
                            boolean zOptBoolean2 = jSONObjectA11.optBoolean("animatable", AbstractC93754aD.A1T(jSONObjectA11.optInt("animatable"), 1));
                            EnumC198359Yq enumC198359Yq = (EnumC198359Yq) AbstractC93764aE.A0U(EnumC198359Yq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "image_source", jSONObjectA11);
                            if (enumC198359Yq == null) {
                                enumC198359Yq = EnumC198359Yq.UNKNOWN;
                            }
                            arrayListA1R.add(new AIImagineMediaInfo(enumC198359Yq, lA0Z2, AbstractC93764aE.A0c("response_id", jSONObjectA11), zOptBoolean, zOptBoolean2));
                        }
                    }
                    if (c7fpAYP != null || (abstractC187648sHA02 = c7fpAYP.A02(C9DE.class, "groups_ugc_metadata")) == null) {
                        strA0c = null;
                        if (c7fpAYP == null) {
                            numA0X = null;
                            if (c7fpAYP != null) {
                                jSONObject = c7fpAYP.A00;
                                if (!jSONObject.isNull("bot_proactive_nudge_type")) {
                                    numA0X2 = AbstractC93744aC.A0X("bot_proactive_nudge_type", jSONObject);
                                } else {
                                    numA0X2 = null;
                                    if (c7fpAYP != null) {
                                    }
                                }
                                strA0A6 = c7fpAYP.A0A(AbstractC165597oP.A00(735));
                            }
                        }
                        return new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, A00(c7fpAYP), immutableListA04, num, numA0X, numA0X2, Integer.valueOf(interfaceC165077nI.AaK(i)), lA0Z, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strA0c, string, strA0A6, arrayListA1R, z3);
                    }
                    strA0c = AbstractC93764aE.A0c("share_to_comment_uri", abstractC187648sHA02.A00);
                    jSONObject2 = c7fpAYP.A00;
                    if (!(!jSONObject2.isNull("bot_proactive_message_type"))) {
                        numA0X = AbstractC93744aC.A0X("bot_proactive_message_type", jSONObject2);
                    }
                    jSONObject = c7fpAYP.A00;
                    if (!jSONObject.isNull("bot_proactive_nudge_type")) {
                    }
                    strA0A6 = c7fpAYP.A0A(AbstractC165597oP.A00(735));
                    return new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, A00(c7fpAYP), immutableListA04, num, numA0X, numA0X2, Integer.valueOf(interfaceC165077nI.AaK(i)), lA0Z, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strA0c, string, strA0A6, arrayListA1R, z3);
                }
                strA0A5 = null;
                z3 = false;
                arrayListA1R = null;
                if (c7fpAYP != null) {
                    arrayListA1R = AnonymousClass177.A1R(immutableListA06);
                    it = immutableListA06.iterator();
                    while (it.hasNext()) {
                    }
                }
                if (c7fpAYP != null) {
                    strA0c = null;
                    if (c7fpAYP == null) {
                        jSONObject2 = c7fpAYP.A00;
                        if (!(!jSONObject2.isNull("bot_proactive_message_type"))) {
                        }
                        jSONObject = c7fpAYP.A00;
                        if (!jSONObject.isNull("bot_proactive_nudge_type")) {
                        }
                        strA0A6 = c7fpAYP.A0A(AbstractC165597oP.A00(735));
                    }
                }
                return new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, A00(c7fpAYP), immutableListA04, num, numA0X, numA0X2, Integer.valueOf(interfaceC165077nI.AaK(i)), lA0Z, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strA0c, string, strA0A6, arrayListA1R, z3);
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C1299569u c1299569u2 = C1299569u.A00;
        C1299669v c1299669v2 = C1299669v.A00;
        C1299869x c1299869x2 = C1299869x.A00;
        C1300069z c1300069z2 = C1300069z.A00;
        C6A1 c6a12 = C6A1.A00;
        C6A3 c6a32 = C6A3.A00;
        final C67T c67t82 = new C67T(context32, fbUserSession2, threadKey2) { // from class: X.686
            public static final String[] A05 = {"https://www.instagram.com/", "https://www.facebook.com/", "https://fb.me/", "fb://", "fb-biz-internal://"};
            public final Context A00;
            public final FbUserSession A01;
            public final ThreadKey A04;
            public final C273418w A03 = C273518x.A00(65574);
            public final C273418w A02 = C273318u.A00(66182);

            {
                this.A00 = context32;
                this.A01 = fbUserSession2;
                this.A04 = threadKey2;
            }

            /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
            @Override // p000X.C67T
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
                String strBIV;
                EnumC130866Dq enumC130866Dq;
                C8Y9 c8y9AYC;
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(capabilities, 6);
                C24750yX.A0G(c6d4, 7);
                if (!interfaceC165077nI.BV5(i) || interfaceC165077nI.BWJ(i) || (strBIV = interfaceC165077nI.BIV(i)) == null || strBIV.length() <= 0) {
                    return null;
                }
                Integer numAYD = interfaceC165077nI.AYD(i);
                int iAzB = interfaceC165077nI.AzB(i);
                String strAzS = interfaceC165077nI.AzS(i);
                Integer numAYE = interfaceC165077nI.AYE(i);
                Long lA0b = numAYE != null ? C18O.A0b(numAYE) : null;
                String strAYG = interfaceC165077nI.AYG(i);
                String strAYH = interfaceC165077nI.AYH(i);
                String strAXK = interfaceC165077nI.AXK(i);
                Long lA0Z = null;
                if (strAXK != null && strAXK.length() != 0) {
                    String[] strArr = A05;
                    int i3 = 0;
                    while (!C24750yX.A0W(strArr[i3], 1, strAXK)) {
                        i3++;
                        if (i3 >= 5) {
                            strAXK = null;
                            break;
                        }
                    }
                } else {
                    strAXK = null;
                    break;
                }
                InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                Long lAYF = interfaceC165077nI.AYF(i);
                if (lAYF == null) {
                    if (interfaceC113135SiB8u != null && (c8y9AYC = interfaceC113135SiB8u.AYC()) != null) {
                        lA0Z = AbstractC93744aC.A0Z("target_id", c8y9AYC.A00);
                    }
                    lAYF = lA0Z;
                }
                FbUserSession fbUserSession2 = this.A01;
                boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159629171436822L);
                String str = strAYH == null ? "" : strAYH;
                ThreadKey threadKey2 = this.A04;
                if (str.equals("admin_msg_view_genai_task")) {
                    ((C27834D8r) C272118f.A01(69309)).A02(EnumC26017CNr.ADMIN_TEXT, EnumC26019CNt.ADMIN_MESSAGE, threadKey2, lAYF, lA0b, AbstractC93754aD.A0s(lA0b));
                }
                C6FR c6fr = new C6FR();
                if (iAzB == 2 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325484770712102L) && (strBIV = ((Resources) this.A03.A00.get()).getString(2132022287)) == null) {
                    C24750yX.A0F(strBIV);
                }
                c6fr.A02 = strBIV;
                if (C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_lead") || C24750yX.areEqual(strAYH, "admin_msg_business_detected_outcome_order")) {
                    enumC130866Dq = EnumC130866Dq.A0B;
                } else if (C24750yX.areEqual(strAYH, "admin_msg_faq_fuzzy_match")) {
                    enumC130866Dq = EnumC130866Dq.A05;
                } else if (C24750yX.areEqual(strAYH, "admin_add_knowledge")) {
                    enumC130866Dq = EnumC130866Dq.A07;
                } else if (C24750yX.areEqual(strAYH, "admin_msg_change_thread_limit_sharing_permission")) {
                    enumC130866Dq = EnumC130866Dq.A0K;
                } else if (numAYD != null && numAYD.intValue() == 15) {
                    enumC130866Dq = EnumC130866Dq.A04;
                } else if (iAzB == 2) {
                    enumC130866Dq = EnumC130866Dq.A0D;
                } else if (iAzB == 13) {
                    enumC130866Dq = EnumC130866Dq.A0A;
                } else if (iAzB == 34) {
                    enumC130866Dq = EnumC130866Dq.A0J;
                } else if (iAzB == 46) {
                    enumC130866Dq = EnumC130866Dq.A0O;
                } else if (iAzB == 51) {
                    enumC130866Dq = EnumC130866Dq.A0I;
                } else if (iAzB == 54) {
                    enumC130866Dq = EnumC130866Dq.A0P;
                } else if (iAzB != 57) {
                    if (iAzB == 26) {
                        enumC130866Dq = EnumC130866Dq.A0G;
                    } else if (iAzB == 27 || iAzB == 31) {
                        enumC130866Dq = EnumC130866Dq.A0C;
                    } else if (iAzB != 32) {
                        switch (iAzB) {
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                enumC130866Dq = EnumC130866Dq.A0E;
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                enumC130866Dq = EnumC130866Dq.A0F;
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                enumC130866Dq = EnumC130866Dq.A0L;
                                break;
                            default:
                                enumC130866Dq = EnumC130866Dq.A03;
                                break;
                        }
                    } else {
                        enumC130866Dq = EnumC130866Dq.A06;
                    }
                }
                c6fr.A01 = enumC130866Dq;
                c6fr.A03 = (iAzB == 2 && zAc43) ? AbstractC93744aC.A06(this.A03).getString(2132022289) : null;
                c6fr.A04 = iAzB != 2 ? iAzB == 26 : zAc43;
                C6FT c6ft = (C6FT) this.A02.A00.get();
                Context context422 = this.A00;
                if (strAzS == null) {
                    C24750yX.A0F(strAzS);
                }
                c6fr.A00 = c6ft.A01(context422, fbUserSession2, capabilities, lA0b, lAYF, strAzS, strAYG, strAYH, strAXK, iAzB);
                return c6fr;
            }
        };
        C68G c68g362 = new C68G(fbUserSession2, c67t82) { // from class: X.6A5
            public final C67T A00;
            public final FbUserSession A01;
            public final InterfaceC21907AcR A02 = C6A6.A00;

            {
                this.A00 = c67t82;
                this.A01 = fbUserSession2;
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A02;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
            @Override // p000X.C68G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(interfaceC161537hH, 4);
                C24750yX.A0G(interfaceC163177k1, 5);
                C24750yX.A0G(c6d4, 6);
                boolean z3 = false;
                if (interfaceC165077nI.BV5(i)) {
                    if (C24750yX.areEqual(interfaceC165077nI.AYH(i), "admin_msg_poll_details")) {
                        z3 = true;
                    } else if (c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (C18N.A04(ecs) != 0 && c6dj.AZp(0) == 7 && C24750yX.areEqual(ecs.mResultSet.getString(0, 45), C18M.A00(616))) {
                        }
                    }
                }
                if (z3) {
                    C67T c67t92 = this.A00;
                    int i2 = c6d4.A01;
                    Capabilities capabilities = Capabilities.A02;
                    AbstractC187598s8 abstractC187598s8A4p = c67t92.A4p(c186328po, null, interfaceC165077nI, interfaceC21890AcA, capabilities, c6d4, i, i2);
                    if (abstractC187598s8A4p != null) {
                        C6B2 c6b2 = (C6B2) AbstractC272018e.A05(69087);
                        String strAzS = interfaceC165077nI.AzS(i);
                        C24750yX.A0C(strAzS);
                        abstractC187598s8A4p.A08 = strAzS;
                        C130856Dp c130856Dp = new C130856Dp((C6FR) abstractC187598s8A4p);
                        C6BA c6ba = C6BA.A00;
                        C24750yX.A0D(c6ba);
                        InterfaceC164647mX interfaceC164647mXCjJ = c6b2.CjJ(c6ba, capabilities, c130856Dp);
                        C24750yX.A0K(interfaceC164647mXCjJ, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.admin.AdminMessage");
                        return new C9IU((C130856Dp) interfaceC164647mXCjJ);
                    }
                }
                return null;
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C6A7 c6a72 = C6A7.A00;
        C6A9 c6a92 = C6A9.A00;
        final C6AB r22 = new Object() { // from class: X.6AB
        };
        C68G c68g372 = new C68G(fbUserSession2, r22) { // from class: X.6AC
            public final FbUserSession A00;
            public final C6AB A02;
            public final C273418w A01 = C273518x.A00(65574);
            public final InterfaceC21907AcR A04 = C6AD.A00;
            public final Set A03 = AbstractC061004r.A0G(new Integer[]{4, 6});

            {
                this.A00 = fbUserSession2;
                this.A02 = r22;
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A04;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.C68G
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                String string;
                C9ZE c9ze;
                C62112rg c62112rgA0A;
                C24750yX.A0G(c6d4, 6);
                if (c6dj == 0) {
                    return null;
                }
                ECS ecs = (ECS) c6dj;
                if (ecs.mResultSet.getCount() == 0) {
                    return null;
                }
                int i2 = 0;
                if (c6dj.AZp(0) != 7) {
                    return null;
                }
                Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 178);
                if (AbstractC12100Xa.A15(this.A03, nullableInteger) && (string = ecs.mResultSet.getString(0, 179)) != null) {
                    C9YY c9yy = C9YY.A06;
                    C9YY[] c9yyArrValues = C9YY.values();
                    int length = c9yyArrValues.length;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        C9YY c9yy2 = c9yyArrValues[i2];
                        String strName = c9yy2.name();
                        if (strName != null && strName.equalsIgnoreCase(string)) {
                            c9yy = c9yy2;
                            break;
                        }
                        i2++;
                    }
                    EnumC179168bY enumC179168bY = c9yy.category;
                    if (enumC179168bY != EnumC179168bY.A02 || C18N.A1X(C1CO.A03(), 72340752641890128L)) {
                        if (C5OR.A05(c6d4.A01)) {
                            AbstractC272018e.A05(148061);
                            String strA00 = A0D.A00(nullableInteger, string);
                            if (strA00 != null) {
                                C9ZE[] c9zeArrValues = C9ZE.values();
                                int length2 = c9zeArrValues.length;
                                for (int i3 = 0; i3 < length2; i3++) {
                                    c9ze = c9zeArrValues[i3];
                                    String strName2 = c9ze.name();
                                    if (strName2 != null && strName2.equalsIgnoreCase(strA00)) {
                                        break;
                                    }
                                }
                                c9ze = null;
                                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1891));
                                if (c62112rgA0A.isSampled() && c9ze != null) {
                                    c62112rgA0A.A5q(c9ze, "inform_treatment_type");
                                    c62112rgA0A.A7f("inform_treatment_name", string);
                                    c62112rgA0A.Beo();
                                }
                            } else {
                                c9ze = null;
                                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1891));
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A5q(c9ze, "inform_treatment_type");
                                    c62112rgA0A.A7f("inform_treatment_name", string);
                                    c62112rgA0A.Beo();
                                }
                            }
                        }
                        return new C186408pw(enumC179168bY.A01(), AbstractC93744aC.A0k(AbstractC93744aC.A06(this.A01), enumC179168bY.A00(null)));
                    }
                }
                return null;
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C6AE c6ae2 = C6AE.A01;
        C6AG c6ag2 = C6AG.A00;
        final List listA022 = C67H.A02(fbUserSession2, threadKey2, c67h);
        C68G c68g382 = new C68G(fbUserSession2, listA022) { // from class: X.6AT
            public final List A00;
            public final FbUserSession A01;
            public final InterfaceC21907AcR A02 = C69U.A00;

            {
                this.A01 = fbUserSession2;
                this.A00 = listA022;
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A02;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.C68G
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
                    return null;
                }
                return C6SH.A00.A00(c6dj, "XmaCustomTemplateMetadataAdder", this.A00, false);
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C6AU c6au2 = C6AU.A00;
        C6AW c6aw2 = C6AW.A01;
        boolean zA122 = threadKey2.A12();
        System.arraycopy(new C68G[]{c69l2, c68g322, c68g332, c1298269h2, c1298469j2, c68g342, c1298969o2, null, c1299169q2, c68g352, c1299569u2, c1299669v2, c1299869x2, c1300069z2, c6a12, c6a32, c68g362, c6a72, c6a92, c68g372, c6ae2, c6ag2, c68g382, c6au2, c6aw2, (!zA122 || zA0q) ? C6AY.A00 : null, new C68G(fbUserSession2, threadKey2) { // from class: X.5Su
            public final FbUserSession A00;
            public final C113205Sr A01;
            public final C130036Ac A02;
            public final C130046Ad A03;
            public final InterfaceC21907AcR A04 = C130016Aa.A00;

            public C5Su(final FbUserSession fbUserSession2, final ThreadKey threadKey2) {
                this.A00 = fbUserSession2;
                this.A01 = (C113205Sr) C1C7.A02(null, fbUserSession2, 82407);
                this.A02 = ((C130026Ab) C1C7.A02(null, fbUserSession2, 68488)).A00(threadKey2);
                this.A03 = (C130046Ad) C1C7.A02(null, fbUserSession2, 69469);
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A04;
            }

            @Override // p000X.C68G
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
                C24750yX.A0G(c186328po, 0);
                C24750yX.A0G(interfaceC165077nI, 1);
                C24750yX.A0G(interfaceC21890AcA, 3);
                C24750yX.A0G(interfaceC161537hH, 4);
                C24750yX.A0G(interfaceC163177k1, 5);
                C24750yX.A0G(c6d4, 6);
                InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
                String strAzS = interfaceC165077nI.AzS(i);
                C24750yX.A0C(strAzS);
                boolean zA01 = this.A01.A01();
                C130046Ad c130046Ad = this.A03;
                C130036Ac c130036Ac = this.A02;
                String strAzS2 = interfaceC165077nI.AzS(i);
                C24750yX.A0C(strAzS2);
                List list = (List) ((Map) c130036Ac.A01.getValue()).get(strAzS2);
                if (list == null) {
                    list = C17700kr.A00;
                }
                return AbstractC113235Sv.A00(interfaceC113135SiB8u, c6dj, c130046Ad, strAzS, list, zA01);
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        }}, 0, c68gArr32, 0, 27);
        C130056Ae c130056Ae2 = C130056Ae.A00;
        if (zA122) {
        }
        C68G c68g392 = new C68G(fbUserSession2, threadKey2) { // from class: X.6Ai
            public final FbUserSession A00;
            public final ThreadKey A02;
            public final InterfaceC21907AcR A03 = C130106Aj.A00;
            public final C273418w A01 = C273518x.A00(69022);

            {
                this.A00 = fbUserSession2;
                this.A02 = threadKey2;
            }

            private final C186338pp A00(InterfaceC1519178w interfaceC1519178w, C139816gW c139816gW, List list) {
                InterfaceC1519178w interfaceC1519178w2;
                C186418px c186418px = (C186418px) AbstractC12100Xa.A0a(list, 0);
                if (c186418px != null && (interfaceC1519178w2 = (InterfaceC1519178w) c186418px.A00) != null && (interfaceC1519178w2 instanceof C130906Du)) {
                    String str = ((C130906Du) interfaceC1519178w2).A06;
                    if (AbstractC18140lj.A0c(str, C6FS.A0E.actionName, true) || AbstractC18140lj.A0c(str, C6FS.A0F.actionName, true)) {
                        return new C186338pp(interfaceC1519178w, c139816gW, list);
                    }
                }
                return null;
            }

            @Override // p000X.C68G
            public InterfaceC21907AcR Auz() {
                return this.A03;
            }

            /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
            
                if (r9 == null) goto L43;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0238  */
            @Override // p000X.C68G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws Resources.NotFoundException, UnsupportedEncodingException {
                C139066fH c139066fHA0E;
                C139816gW c139816gW;
                InterfaceC1519178w interfaceC1519178wA01;
                InterfaceC1519178w c130906Du;
                List listA0C42;
                AbstractC187648sH abstractC187648sHA02;
                C139056fG c139056fGAgD;
                InterfaceC165277nf interfaceC165277nfA0H;
                C9DZ c9dzAAJ;
                C9DQ c9dqA0E;
                String strA0A;
                C9DZ c9dzAAJ2;
                C9DQ c9dqA0E2;
                AbstractC187648sH abstractC187648sH;
                String strA0A2;
                Uri uriA0H;
                InterfaceC165277nf interfaceC165277nfA0H2;
                C9DZ c9dzAAJ3;
                C9DQ c9dqA0E3;
                AbstractC187648sH abstractC187648sH2;
                C7G2 c7g2;
                AbstractC187648sH abstractC187648sHA022;
                String strA0A3;
                Uri uriA04;
                C186338pp c186338ppA00 = null;
                if (c6dj != 0) {
                    ECS ecs = (ECS) c6dj;
                    if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
                        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                        if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null) {
                            c139066fHA0E = c139056fGAgD.A0E();
                            if (c139066fHA0E != null && (interfaceC165277nfA0H = c139066fHA0E.A0H()) != null && interfaceC165277nfA0H.AAJ() != null) {
                                c139816gW = null;
                                if (!C18N.A1X(C1CO.A08(), 2342168360840354089L) && (interfaceC165277nfA0H2 = c139066fHA0E.A0H()) != null && (c9dzAAJ3 = interfaceC165277nfA0H2.AAJ()) != null && (c9dqA0E3 = c9dzAAJ3.A0E()) != null && (abstractC187648sH2 = (AbstractC187648sH) AbstractC12100Xa.A0a(c9dqA0E3.A07("attributions", C7G3.class), 0)) != null && (abstractC187648sHA022 = (c7g2 = new C7G2(abstractC187648sH2.A00)).A02(C7G1.class, "image")) != null && (strA0A3 = new C7A7(abstractC187648sHA022.A00).A0A("url")) != null) {
                                    try {
                                        uriA04 = C0C4.A04(strA0A3);
                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                        uriA04 = null;
                                    }
                                    String strA0A4 = c7g2.A0A("title");
                                    if (strA0A4 == null) {
                                        strA0A4 = "";
                                    }
                                    if (strA0A4.length() > 0) {
                                        String strA0A5 = c7g2.A0A("title");
                                        if (strA0A5 == null) {
                                            strA0A5 = "";
                                        }
                                        String strA0A6 = c7g2.A0A("subtitle");
                                        if (strA0A6 == null) {
                                            strA0A6 = "";
                                        }
                                        c139816gW = new C139816gW(uriA04, C6SD.A04, C0RG.A00, strA0A5, strA0A6);
                                    } else {
                                        String strA0A7 = c7g2.A0A("subtitle");
                                        if (strA0A7 == null) {
                                            strA0A7 = "";
                                        }
                                        if (strA0A7.length() > 0 || uriA04 != null) {
                                        }
                                    }
                                }
                                InterfaceC165277nf interfaceC165277nfA0H3 = c139066fHA0E.A0H();
                                c130906Du = (interfaceC165277nfA0H3 == null || (c9dzAAJ2 = interfaceC165277nfA0H3.AAJ()) == null || (c9dqA0E2 = c9dzAAJ2.A0E()) == null || (abstractC187648sH = (AbstractC187648sH) AbstractC12100Xa.A0a(c9dqA0E2.A07("attributions", C7G3.class), 0)) == null || (strA0A2 = new C7G2(abstractC187648sH.A00).A0A("search_query_url")) == null || (uriA0H = AbstractC93754aD.A0H(strA0A2, C6S9.A03)) == null) ? C6FS.A1W : new C130906Du(uriA0H, uriA0H, null, null, null, "xma_open_native");
                                InterfaceC165277nf interfaceC165277nfA0H4 = c139066fHA0E.A0H();
                                if (interfaceC165277nfA0H4 == null || (c9dzAAJ = interfaceC165277nfA0H4.AAJ()) == null || (c9dqA0E = c9dzAAJ.A0E()) == null || (strA0A = c9dqA0E.A0A("sources_url")) == null) {
                                    listA0C42 = C17700kr.A00;
                                } else {
                                    C03L c03l = new C03L("\\[[^\\]]*\\]");
                                    String strDecode = URLDecoder.decode(strA0A, "UTF-8");
                                    C24750yX.A0F(strDecode);
                                    Uri uri = Uri.parse(c03l.A03(strDecode, C160967gM.A00));
                                    C24750yX.A0C(uri);
                                    String queryParameter = uri.getQueryParameter("header");
                                    if (queryParameter == null) {
                                        queryParameter = AbstractC93744aC.A0k(AbstractC93744aC.A06(C6S9.A00), 2132026584);
                                    }
                                    listA0C42 = C24750yX.A07(new C186418px(new C130906Du(uri, uri, null, null, null, C6FS.A0F.actionName), queryParameter));
                                }
                            }
                            return A00(c130906Du, c139816gW, listA0C42);
                        }
                        c139066fHA0E = null;
                        if (this.A02.A15()) {
                            c186338ppA00 = A00(C6S9.A03(c139066fHA0E), C6S9.A04((c139066fHA0E == null || (abstractC187648sHA02 = c139066fHA0E.A02(C139226fX.class, "header")) == null) ? null : new C7AB(abstractC187648sHA02.A00)), C6S9.A01.A07(c139066fHA0E));
                        }
                        String string = ecs.mResultSet.getString(0, 151);
                        if (string == null) {
                            string = "";
                        }
                        String string2 = ecs.mResultSet.getString(0, 152);
                        if (string2 == null) {
                            string2 = "";
                        }
                        C0M4 c0m42 = this.A01.A00;
                        Uri uriA02 = ((C134166Rq) c0m42.get()).A02(c6dj);
                        c139816gW = ((string.length() > 0 || string2.length() > 0 || uriA02 != null) && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168360840354089L)) ? new C139816gW(uriA02, C6SD.A04, C0RG.A00, string, string2) : null;
                        C134166Rq c134166Rq = (C134166Rq) c0m42.get();
                        String string3 = ecs.mResultSet.getString(0, 42);
                        if (string3 == null) {
                            interfaceC1519178wA01 = C6FS.A1W;
                        } else {
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                            FbUserSession fbUserSession2 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy);
                            interfaceC1519178wA01 = C134166Rq.A01(c134166Rq, ecs.mResultSet.getNullableInteger(0, 40), ecs.mResultSet.getNullableLong(0, 100), string3, c6dj.AjB(), ecs.mResultSet.getString(0, 97));
                        }
                        c130906Du = interfaceC1519178wA01;
                        C134166Rq c134166Rq2 = (C134166Rq) c0m42.get();
                        listA0C42 = AbstractC061004r.A0C(new C186418px[]{C134166Rq.A00(c134166Rq2, new C22457Alx(0, 37, c6dj), new C22457Alx(0, 38, c6dj), new C22457Alx(0, 39, c6dj), new C22457Alx(0, 40, c6dj), new C22457Alx(0, 41, c6dj), new C22457Alx(0, 42, c6dj)), C134166Rq.A00(c134166Rq2, new C22457Alx(0, 43, c6dj), new C22457Alx(0, 44, c6dj), new C22457Alx(0, 45, c6dj), new C22457Alx(0, 28, c6dj), new C22457Alx(0, 29, c6dj), new C22457Alx(0, 30, c6dj)), C134166Rq.A00(c134166Rq2, new C22457Alx(0, 31, c6dj), new C22457Alx(0, 32, c6dj), new C22457Alx(0, 33, c6dj), new C22457Alx(0, 34, c6dj), new C22457Alx(0, 35, c6dj), new C22457Alx(0, 36, c6dj))});
                        return A00(c130906Du, c139816gW, listA0C42);
                    }
                }
                return c186338ppA00;
            }

            @Override // p000X.C68G
            public Integer BAX() {
                return null;
            }
        };
        C130116Ak c130116Ak2 = C130116Ak.A00;
        C130136Am c130136Am2 = C130136Am.A00;
        C130146An c130146An2 = C130146An.A00;
        c67h.A0A.A00.get();
        System.arraycopy(new C68G[]{c130056Ae2, c130076Ag, c68g392, c130116Ak2, c130136Am2, null, c130146An2, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342711147504685L) ? C130176Aq.A00 : null, C130196As.A00}, 0, c68gArr32, 27, 9);
        final List arrayListA0e2 = AbstractC12100Xa.A0e(AbstractC061004r.A0C(c68gArr32), collectionA1F);
        final List listA0C42 = AbstractC061004r.A0C(new InterfaceC164037lT[]{C130206At.A00, C130216Au.A00, C159547dw.A00});
        final List listA012 = C67H.A01(fbUserSession2, threadKey2, c67h);
        final InterfaceC163237k7 interfaceC163237k72 = new InterfaceC163237k7(listA012) { // from class: X.6Ax
            public final List A00;

            {
                this.A00 = listA012;
            }

            @Override // p000X.InterfaceC163237k7
            public ImmutableList Ciy(ImmutableList immutableList) {
                C24750yX.A0G(immutableList, 0);
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    immutableList = ((InterfaceC163237k7) it.next()).Ciy(immutableList);
                }
                return immutableList;
            }
        };
        final InterfaceC163117jv interfaceC163117jv122 = c67h.A0F;
        final HOV hov2 = new HOV(context, fbUserSession2, interfaceC163117jv122, c68f2, interfaceC163237k72, immutableListBuild2, arrayListA0e2, listA0C42) { // from class: X.6Ay
            public Number A00;
            public List A01;
            public final FbUserSession A02;
            public final C273418w A03;
            public final C273418w A04;
            public final InterfaceC163117jv A05;
            public final C130266Az A06;
            public final C68F A07;
            public final InterfaceC163237k7 A08;
            public final List A09;
            public final Context A0A;

            {
                C24750yX.A0G(context, 1);
                C24750yX.A0G(interfaceC163117jv122, 7);
                this.A0A = context;
                this.A07 = c68f2;
                this.A09 = listA0C42;
                this.A05 = interfaceC163117jv122;
                this.A02 = fbUserSession2;
                AbstractC272018e.A0F((C4MP) new C271918d(context, 146).get());
                try {
                    C130266Az c130266Az = new C130266Az(context, fbUserSession2, immutableListBuild2, arrayListA0e2);
                    AbstractC272018e.A0D();
                    this.A06 = c130266Az;
                    this.A08 = interfaceC163237k72;
                    this.A03 = C273318u.A00(68595);
                    this.A04 = C273318u.A01(context, 67097);
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:117:0x036f  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x03d3  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x03f0  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x0471  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x047f  */
            /* JADX WARN: Removed duplicated region for block: B:177:0x04ba  */
            /* JADX WARN: Removed duplicated region for block: B:184:0x04d5  */
            /* JADX WARN: Removed duplicated region for block: B:209:0x0552  */
            /* JADX WARN: Removed duplicated region for block: B:218:0x0592  */
            /* JADX WARN: Removed duplicated region for block: B:221:0x05bd  */
            /* JADX WARN: Removed duplicated region for block: B:222:0x05bf  */
            /* JADX WARN: Removed duplicated region for block: B:223:0x05c1  */
            /* JADX WARN: Removed duplicated region for block: B:224:0x05c4  */
            /* JADX WARN: Removed duplicated region for block: B:225:0x05c7  */
            /* JADX WARN: Removed duplicated region for block: B:226:0x05ca  */
            /* JADX WARN: Removed duplicated region for block: B:227:0x05cd  */
            /* JADX WARN: Removed duplicated region for block: B:228:0x05d0  */
            /* JADX WARN: Removed duplicated region for block: B:229:0x05d3  */
            /* JADX WARN: Removed duplicated region for block: B:230:0x05d6  */
            /* JADX WARN: Removed duplicated region for block: B:232:0x05dd  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x05e0  */
            @Override // p000X.HOV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) throws Throwable {
                int i;
                ImmutableList immutableListBuild22;
                Capabilities capabilitiesA00;
                ArrayList arrayList;
                ImmutableList.Builder builder22;
                boolean z3;
                C0M4 c0m42;
                ImmutableList immutableListA08;
                int iA01;
                boolean z4;
                boolean z5;
                String str;
                C6FS c6fs;
                C6FS c6fs2;
                C6FS c6fs3;
                C6FS c6fs4;
                C6FS c6fs5;
                C6FS c6fs6;
                C6FS c6fs7;
                C6FS c6fs8;
                C6FS c6fs9;
                C6FS c6fs10;
                C5TO c5to;
                int iIntValue;
                InterfaceC164647mX interfaceC164647mXA00;
                C112255Nq c112255Nq = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq, 0);
                C112265Nr c112265Nr = c112255Nq.A00;
                C5O7 c5o7 = (C5O7) c112265Nr.A04;
                if (c5o7 == null) {
                    ImmutableList immutableList = AbstractC130346Bj.A00;
                    C130356Bk c130356Bk = new C130356Bk();
                    c130356Bk.A02(immutableList);
                    c130356Bk.A01(C130366Bl.A00);
                    c130356Bk.A0E = c112265Nr.A05;
                    c130356Bk.A00 = c112265Nr.A02;
                    return new C130386Bn(c130356Bk);
                }
                C112415Ol c112415Ol = c5o7.A06;
                final InterfaceC165077nI interfaceC165077nI = c112415Ol != null ? c112415Ol.A04 : null;
                InterfaceC162797jO interfaceC162797jO = c5o7.A04;
                if (((ECS) interfaceC162797jO).mResultSet.getCount() <= 0 || interfaceC165077nI == null) {
                    ImmutableList immutableList2 = AbstractC130346Bj.A00;
                    return AbstractC130346Bj.A00(c112265Nr, Capabilities.A02, null, ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of(), false);
                }
                C6D0.A01.execute(new Runnable() { // from class: X.6D2
                    public static final String __redex_internal_original_name = "CMCDCacheWriteHandler$processData$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0M4 c0m43 = C6D0.A00.A00;
                        if (((C1LO) c0m43.get()).A07 && ((C1LO) c0m43.get()).A06) {
                            InterfaceC165077nI interfaceC165077nI2 = interfaceC165077nI;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            int count = interfaceC165077nI2.getCount();
                            for (int count2 = interfaceC165077nI2.getCount() > 32 ? interfaceC165077nI2.getCount() - 32 : 0; count2 < count; count2++) {
                                String strBA4 = interfaceC165077nI2.BA4(count2);
                                if (strBA4 != null) {
                                    arrayListA0t.add(strBA4);
                                }
                                String strBIV = interfaceC165077nI2.BIV(count2);
                                if (strBIV != null) {
                                    arrayListA0t.add(strBIV);
                                }
                                String strBA6 = interfaceC165077nI2.BA6(count2);
                                if (strBA6 != null) {
                                    arrayListA0t.add(strBA6);
                                }
                            }
                            AbstractC48589NBf.A00(MG0.A02, arrayListA0t);
                        }
                    }
                });
                C6D4 c6d4 = new C6D4(interfaceC162797jO);
                C02M.A05("MailboxMessageListAdapter.adapt", -1298567573);
                int iA012 = C5OR.A01(interfaceC162797jO);
                C0M4 c0m43 = this.A04.A00;
                C6D5 c6d5 = (C6D5) c0m43.get();
                FbUserSession fbUserSession2 = this.A02;
                InterfaceC21890AcA interfaceC21890AcA = c5o7.A02;
                C5W0 c5w0A06 = c6d5.A06(interfaceC21890AcA, iA012);
                ImmutableList immutableListA082 = ((C6D5) c0m43.get()).A08(fbUserSession2, interfaceC21890AcA, iA012);
                int iA00 = C03S.A00(AnonymousClass177.A1Q(immutableListA082, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                Iterator<E> it = immutableListA082.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    linkedHashMap.put(((C5W0) next).A06, next);
                }
                C6D5 c6d52 = (C6D5) c0m43.get();
                InterfaceC161537hH interfaceC161537hH = c5o7.A01;
                C24750yX.A0G(interfaceC161537hH, 1);
                C02M.A05("ParticipantAdapterUtil.getNonParticipantSenders", 177668794);
                try {
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    int count = ((C112355Oc) interfaceC161537hH).mResultSet.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        builder3.add((Object) C6D5.A03(interfaceC161537hH, c6d52, i2, iA012));
                    }
                    immutableListBuild22 = builder3.build();
                    C24750yX.A0C(immutableListBuild22);
                    C02M.A00(-1255822098);
                    int iA002 = C03S.A00(AnonymousClass177.A1Q(immutableListBuild22, 10));
                    if (iA002 < 16) {
                        iA002 = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA002);
                    Iterator<E> it2 = immutableListBuild22.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        linkedHashMap2.put(((C5W0) next2).A06, next2);
                    }
                    capabilitiesA00 = ((C130706Cy) this.A03.A00.get()).A00(interfaceC162797jO, immutableListA082);
                    arrayList = new ArrayList();
                    C186328po c186328po = new C186328po(2, c5w0A06, linkedHashMap, linkedHashMap2);
                    builder22 = new ImmutableList.Builder();
                    z3 = false;
                    for (final int count2 = interfaceC165077nI.getCount() - 1; -1 < count2; count2--) {
                        C6DJ c6dj = (C6DJ) this.A05.AWM(interfaceC165077nI, count2);
                        C130266Az c130266Az = this.A06;
                        C24750yX.A0G(interfaceC21890AcA, 4);
                        C24750yX.A0G(capabilitiesA00, 8);
                        Iterator<E> it3 = c130266Az.A01.A00.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                interfaceC164647mXA00 = null;
                                break;
                            }
                            AbstractC187598s8 abstractC187598s8A4p = ((C67T) it3.next()).A4p(c186328po, c6dj, interfaceC165077nI, interfaceC21890AcA, capabilitiesA00, c6d4, count2, iA012);
                            if (abstractC187598s8A4p != null) {
                                C1C7.A02(null, fbUserSession2, 66199);
                                ((C6DW) c130266Az.A00.A00.get()).A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, abstractC187598s8A4p, count2, iA012);
                                InterfaceC163177k1 interfaceC163177k1 = new InterfaceC163177k1(interfaceC165077nI, count2) { // from class: X.6DX
                                    public final int A00;
                                    public final InterfaceC165077nI A01;

                                    {
                                        this.A01 = interfaceC165077nI;
                                        this.A00 = count2;
                                    }

                                    @Override // p000X.InterfaceC163177k1
                                    public InterfaceC113135Si B8s() {
                                        return this.A01.B8u(this.A00);
                                    }
                                };
                                for (C68G c68g40 : c130266Az.A02) {
                                    Integer numBAX = c68g40.BAX();
                                    if (numBAX == null || capabilitiesA00.A00(numBAX.intValue())) {
                                        InterfaceC118405he interfaceC118405heB0E = c68g40.B0E(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, count2);
                                        if (interfaceC118405heB0E != null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166724457419344L)) {
                                            abstractC187598s8A4p.A01(c68g40.Auz(), interfaceC118405heB0E);
                                        }
                                    }
                                }
                                interfaceC164647mXA00 = abstractC187598s8A4p.A00();
                                if (interfaceC164647mXA00 != null) {
                                    builder22.add((Object) interfaceC164647mXA00);
                                    if (!z3) {
                                        z3 = false;
                                        if (interfaceC164647mXA00.B09(C130756De.A00) != null) {
                                            z3 = true;
                                        }
                                    }
                                }
                            }
                        }
                        C18960nH.A0P("MailboxMessagesAdapter", "Unable to marshall message with id %s", interfaceC165077nI.AzS(count2));
                        arrayList.add(interfaceC164647mXA00);
                    }
                } catch (Throwable th) {
                    th = th;
                    i = 159404301;
                }
                if (c5o7.A0B && c112415Ol != null && c112415Ol.A01 == 4) {
                    C68F c68f22 = this.A07;
                    C24750yX.A0G(interfaceC21890AcA, 0);
                    C24750yX.A0G(capabilitiesA00, 2);
                    boolean z6 = c68f22.A09;
                    List listA0C5 = z6 ? AbstractC061004r.A0C(new C6FX[]{C68F.A00(c6d4.A05, c6d4.A0I), C68F.A00(c6d4.A06, c6d4.A0J), C68F.A00(c6d4.A07, c6d4.A0K), C68F.A00(c6d4.A08, c6d4.A0L), C68F.A00(c6d4.A09, c6d4.A0M)}) : C17700kr.A00;
                    C0M4 c0m44 = c68f22.A02.A00;
                    C0C9 c0c9 = (C0C9) c0m44.get();
                    FbUserSession fbUserSession3 = c68f22.A01;
                    Long l = c6d4.A0E;
                    String strA04 = ((C0C9) c0m44.get()).A04(l, c6d4.A0Q, c6d4.A0R, c0c9.A05(l != null ? l.longValue() : 0L) && C18N.A1X(c68f22.A06, 72342036837048479L));
                    String str2 = c6d4.A0P;
                    if (str2 != null && str2.length() != 0) {
                        if (((ECS) interfaceC21890AcA).mResultSet.getCount() == 1 && (iA012 == 1 || iA012 == 15)) {
                            c0m42 = c68f22.A03.A00;
                            immutableListA08 = ImmutableList.m411of((Object) ((C6D5) c0m42.get()).A07(interfaceC21890AcA, 0, iA012));
                        } else {
                            c0m42 = c68f22.A03.A00;
                            immutableListA08 = ((C6D5) c0m42.get()).A08(fbUserSession3, interfaceC21890AcA, iA012);
                        }
                        List listCj5 = !z6 ? C17700kr.A00 : c68f22.A07.Cj5(c68f22.A00, interfaceC21890AcA, c6d4, listA0C5);
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession3;
                        if (fbUserSessionImpl.A04) {
                            iA01 = -1;
                        } else {
                            c0m42.get();
                            iA01 = C6D5.A01(interfaceC21890AcA, fbUserSessionImpl.A00);
                        }
                        CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) ((C6D5) c0m42.get()).A07(interfaceC21890AcA, iA01, iA012).A02().A00(CommunityRoleParticipantMetadata.A01);
                        EnumC182658ij enumC182658ij = communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null;
                        Integer num = c6d4.A04;
                        Integer num2 = c6d4.A03;
                        boolean zA03 = C5OR.A03(iA012);
                        boolean z7 = zA03 && (num == null || !((iIntValue = num.intValue()) == 1 || iIntValue == 3)) && (num2 == null || num2.intValue() != 2);
                        if ((iA012 == 152 || z7) && capabilitiesA00.A00(81) && capabilitiesA00.A00(60)) {
                            boolean z8 = enumC182658ij == EnumC182658ij.A02;
                            boolean zA00 = capabilitiesA00.A00(136);
                            boolean z9 = c68f22.A08;
                            if (z9 && immutableListA08.size() == 1) {
                                Object objA0U = AbstractC12100Xa.A0U(immutableListA08);
                                C24750yX.A0C(objA0U);
                                C0M4 c0m45 = c68f22.A05.A00;
                                c0m45.get();
                                if (C6FZ.A00(((C5W0) objA0U).A01(), false)) {
                                    c0m45.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323015163858659L)) {
                                        z4 = true;
                                        if (!C68F.A0A.contains(((C6DA) ((C5W0) immutableListA08.get(0)).A02().A01(C6DA.A01, C6DA.A02)).A00)) {
                                        }
                                        if (((MobileConfigUnsafeContext) ((C32652FTm) c68f22.A04.A00.get()).A00).Ac4(72342504988812113L)) {
                                        }
                                        C6FY c6fy2 = new C6FY();
                                        c6fy2.A06 = str2;
                                        C24750yX.A0G(listCj5, 0);
                                        c6fy2.A07 = listCj5;
                                        C24750yX.A0F(immutableListA08);
                                        C24750yX.A0G(immutableListA08, 0);
                                        c6fy2.A01 = immutableListA08;
                                        c6fy2.A00 = capabilitiesA00;
                                        str = c6d4.A0O;
                                        if (str == null) {
                                            c6fy2.A05((str == null && iA012 == 152) ? enumC182658ij == EnumC182658ij.A02 ? C6FS.A0m : C6FS.A1s : null);
                                            c6fs = C6FS.A1E;
                                            if (str != null) {
                                                c6fs = null;
                                                c6fy2.A05(c6fs);
                                                c6fs2 = C6FS.A2B;
                                                if (!zA00) {
                                                    c6fs2 = null;
                                                    c6fy2.A05(c6fs2);
                                                    C6FS c6fs112 = C6FS.A0s;
                                                    if (!z4) {
                                                    }
                                                    c6fy2.A05(c6fs112);
                                                    C6FS c6fs122 = C6FS.A03;
                                                    if (!capabilitiesA00.A00(27)) {
                                                    }
                                                    c6fy2.A05(c6fs122);
                                                    c6fs3 = C6FS.A0T;
                                                    if (capabilitiesA00.A00(60)) {
                                                        c6fs3 = null;
                                                        c6fy2.A05(c6fs3);
                                                        c6fs4 = C6FS.A1o;
                                                        if (capabilitiesA00.A00(26)) {
                                                            c6fs4 = null;
                                                            c6fy2.A05(c6fs4);
                                                            c6fs5 = C6FS.A0b;
                                                            if (capabilitiesA00.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS)) {
                                                                c6fs5 = null;
                                                                c6fy2.A05(c6fs5);
                                                                C6FS c6fs132 = C6FS.A0V;
                                                                if (!zA00) {
                                                                }
                                                                c6fy2.A05(c6fs132);
                                                                c6fs6 = C6FS.A0W;
                                                                if (zA00) {
                                                                    c6fs6 = null;
                                                                    c6fy2.A05(c6fs6);
                                                                    C6FS c6fs142 = C6FS.A1u;
                                                                    if (!capabilitiesA00.A00(23)) {
                                                                    }
                                                                    c6fy2.A05(c6fs142);
                                                                    c6fs7 = C6FS.A0f;
                                                                    if (iA012 == 201) {
                                                                        c6fs7 = null;
                                                                        c6fy2.A05(c6fs7);
                                                                        c6fs8 = C6FS.A1x;
                                                                        if (iA012 == 201) {
                                                                            c6fs8 = null;
                                                                            c6fy2.A05(c6fs8);
                                                                            c6fs9 = C6FS.A1t;
                                                                            if (iA012 == 201) {
                                                                                c6fs9 = null;
                                                                                c6fy2.A05(c6fs9);
                                                                                C6FS c6fs152 = C6FS.A0o;
                                                                                if (!z8) {
                                                                                }
                                                                                c6fy2.A05(c6fs152);
                                                                                c6fs10 = C6FS.A0U;
                                                                                C131156Fa c131156Fa2 = (C131156Fa) C272118f.A01(66149);
                                                                                if (capabilitiesA00.A00(6)) {
                                                                                    c6fs10 = null;
                                                                                    c6fy2.A05(c6fs10);
                                                                                    c6fy2.A03 = strA04;
                                                                                    c6fy2.A05 = str;
                                                                                    c6fy2.A04 = c6d4.A0N;
                                                                                    c6fy2.A02 = c6d4.A0B;
                                                                                    if (zA03) {
                                                                                    }
                                                                                    c6fy2.A03("header");
                                                                                    builder22.add((Object) new C6Fb(c6fy2));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                z4 = false;
                                if (((MobileConfigUnsafeContext) ((C32652FTm) c68f22.A04.A00.get()).A00).Ac4(72342504988812113L)) {
                                    z5 = false;
                                    if (iA012 != 201) {
                                        z5 = true;
                                    }
                                } else {
                                    z5 = z4;
                                }
                                C6FY c6fy22 = new C6FY();
                                c6fy22.A06 = str2;
                                C24750yX.A0G(listCj5, 0);
                                c6fy22.A07 = listCj5;
                                C24750yX.A0F(immutableListA08);
                                C24750yX.A0G(immutableListA08, 0);
                                c6fy22.A01 = immutableListA08;
                                c6fy22.A00 = capabilitiesA00;
                                str = c6d4.A0O;
                                c6fy22.A05((str == null && iA012 == 152) ? enumC182658ij == EnumC182658ij.A02 ? C6FS.A0m : C6FS.A1s : null);
                                c6fs = C6FS.A1E;
                                if (str != null || iA012 != 152) {
                                    c6fs = null;
                                }
                                c6fy22.A05(c6fs);
                                c6fs2 = C6FS.A2B;
                                if (!zA00 || !z9 || immutableListA08.size() != 1 || ((C5W0) immutableListA08.get(0)).A00() != C2MA.NOT_BLOCKED || ((C5W0) immutableListA08.get(0)).A05 == C0RG.A0N || ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A05 == C0RG.A0B || ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A05 == C0RG.A0E || (!z5 && !capabilitiesA00.A00(8))) {
                                    c6fs2 = null;
                                }
                                c6fy22.A05(c6fs2);
                                C6FS c6fs1122 = C6FS.A0s;
                                if (!z4) {
                                    c6fs1122 = null;
                                }
                                c6fy22.A05(c6fs1122);
                                C6FS c6fs1222 = C6FS.A03;
                                if (!capabilitiesA00.A00(27)) {
                                    c6fs1222 = null;
                                }
                                c6fy22.A05(c6fs1222);
                                c6fs3 = C6FS.A0T;
                                if (capabilitiesA00.A00(60) || z8 || zA03) {
                                    c6fs3 = null;
                                }
                                c6fy22.A05(c6fs3);
                                c6fs4 = C6FS.A1o;
                                if (capabilitiesA00.A00(26) || iA012 == 152 || zA03) {
                                    c6fs4 = null;
                                }
                                c6fy22.A05(c6fs4);
                                c6fs5 = C6FS.A0b;
                                if (capabilitiesA00.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS) || !z7) {
                                    c6fs5 = null;
                                }
                                c6fy22.A05(c6fs5);
                                C6FS c6fs1322 = C6FS.A0V;
                                if (!zA00) {
                                    c6fs1322 = null;
                                }
                                c6fy22.A05(c6fs1322);
                                c6fs6 = C6FS.A0W;
                                if (zA00 || !capabilitiesA00.A00(23)) {
                                    c6fs6 = null;
                                }
                                c6fy22.A05(c6fs6);
                                C6FS c6fs1422 = C6FS.A1u;
                                if (!capabilitiesA00.A00(23)) {
                                    c6fs1422 = null;
                                }
                                c6fy22.A05(c6fs1422);
                                c6fs7 = C6FS.A0f;
                                if (iA012 == 201 || !capabilitiesA00.A00(239) || ((C5W0) immutableListA08.get(0)).A02().A00(C5TO.A0D) == null || !((MobileConfigUnsafeContext) c68f22.A06).Ac4(72340211476271584L)) {
                                    c6fs7 = null;
                                }
                                c6fy22.A05(c6fs7);
                                c6fs8 = C6FS.A1x;
                                if (iA012 == 201 || !capabilitiesA00.A00(244) || (c5to = (C5TO) ((C5W0) immutableListA08.get(0)).A02().A00(C5TO.A0D)) == null || c5to.A08 == null || !((MobileConfigUnsafeContext) c68f22.A06).Ac4(72339824933407809L)) {
                                    c6fs8 = null;
                                }
                                c6fy22.A05(c6fs8);
                                c6fs9 = C6FS.A1t;
                                if (iA012 == 201 || !capabilitiesA00.A00(84)) {
                                    c6fs9 = null;
                                }
                                c6fy22.A05(c6fs9);
                                C6FS c6fs1522 = C6FS.A0o;
                                if (!z8) {
                                    c6fs1522 = null;
                                }
                                c6fy22.A05(c6fs1522);
                                c6fs10 = C6FS.A0U;
                                C131156Fa c131156Fa22 = (C131156Fa) C272118f.A01(66149);
                                if (capabilitiesA00.A00(6) || !c131156Fa22.A01() || !((MobileConfigUnsafeContext) C131156Fa.A00(c131156Fa22)).Ac4(36323045230202680L)) {
                                    c6fs10 = null;
                                }
                                c6fy22.A05(c6fs10);
                                c6fy22.A03 = strA04;
                                c6fy22.A05 = str;
                                c6fy22.A04 = c6d4.A0N;
                                c6fy22.A02 = c6d4.A0B;
                                if (zA03) {
                                    c6fy22.A01(AM5.A00, new C9IL(0, c6d4.A0C, c6d4.A0A));
                                }
                                c6fy22.A03("header");
                                builder22.add((Object) new C6Fb(c6fy22));
                            }
                        }
                        C02M.A00(i);
                        throw th;
                    }
                }
                ImmutableList immutableListBuild3 = builder22.build();
                this.A01 = arrayList;
                this.A00 = c5o7.A07;
                try {
                    InterfaceC163237k7 interfaceC163237k722 = this.A08;
                    C24750yX.A0F(immutableListBuild3);
                    C130386Bn c130386BnA00 = AbstractC130346Bj.A00(c112265Nr, capabilitiesA00, c5w0A06, interfaceC163237k722.Ciy(immutableListBuild3), immutableListA082, immutableListBuild22, this.A09, z3);
                    C02M.A00(897845531);
                    return c130386BnA00;
                } catch (Throwable th2) {
                    th = th2;
                    i = -501788050;
                }
            }
        };
        final Set setSingleton2 = Collections.singleton(c67p);
        C24750yX.A0C(setSingleton2);
        return new HOV(fbUserSession2, hov2, setSingleton2) { // from class: X.6B1
            public final HOV A00;
            public final Set A01;
            public final FbUserSession A02;

            {
                this.A02 = fbUserSession2;
                this.A00 = hov2;
                this.A01 = setSingleton2;
            }

            @Override // p000X.HOV
            public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                C112415Ol c112415Ol;
                InterfaceC165077nI interfaceC165077nI;
                C112255Nq c112255Nq = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq, 0);
                Set<C67P> set = this.A01;
                for (C67P c67p2 : set) {
                    ThreadKey threadKey2 = c67p2.A02;
                    int iHashCode = threadKey2.A0z().hashCode();
                    C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
                    if (c5o7 != null && (c112415Ol = c5o7.A06) != null && (interfaceC165077nI = c112415Ol.A04) != null) {
                        interfaceC165077nI.getCount();
                    }
                    C25W.A01(null, new MessageListAdaptStart(iHashCode));
                    C67R c67r = c67p2.A00;
                    ThreadKey threadKey3 = c67r.A03;
                    C67R.A00(c67r, "MAILBOX_MESSAGE_LIST_ADAPT_START", threadKey3.A0z().hashCode(), ((C112185Nj) c67r.A02.A00.get()).A00(threadKey3));
                    C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptStart(threadKey2, c5o7 != null ? c5o7.A0A : null));
                }
                Object objA4k = this.A00.A4k(c112255Nq, null);
                for (C67P c67p3 : set) {
                    ThreadKey threadKey4 = c67p3.A02;
                    C25W.A01(null, new MessageListAdaptEnd(threadKey4.A0z().hashCode()));
                    C67R c67r2 = c67p3.A00;
                    ThreadKey threadKey5 = c67r2.A03;
                    C67R.A00(c67r2, "MAILBOX_MESSAGE_LIST_ADAPT_END", threadKey5.A0z().hashCode(), ((C112185Nj) c67r2.A02.A00.get()).A00(threadKey5));
                    InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                    C5O7 c5o72 = (C5O7) c112255Nq.A00.A04;
                    interfaceC875945wA00.Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptEnd(threadKey4, c5o72 != null ? c5o72.A0A : null));
                }
                return objA4k;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018c A[PHI: r12
      0x018c: PHI (r12v3 X.7k5) = (r12v2 X.7k5), (r12v5 X.7k5), (r12v5 X.7k5) binds: [B:82:0x0188, B:54:0x00d7, B:56:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC164377m3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163097jt AfB(final ThreadKey threadKey) {
        InterfaceC163217k5 interfaceC163217k5;
        InterfaceC163217k5 interfaceC163217k52;
        InterfaceC163217k5 interfaceC163217k53;
        C24750yX.A0G(threadKey, 0);
        final Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        Object objA05 = AbstractC272018e.A05(69087);
        AbstractC272018e.A05(69031);
        final FbUserSession fbUserSession = this.A00;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68666);
        C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 68665);
        Object objA052 = AbstractC272018e.A05(68597);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(147);
        AbstractC272018e.A05(68998);
        C6B6 c6b6 = new C6B6();
        C69K c69k = (C69K) C272118f.A01(82952);
        C6B7 c6b7 = new C6B7(threadKey, this);
        final C6BA c6ba = C6BA.A00;
        C24750yX.A0D(c6ba);
        InterfaceC163217k5 interfaceC163217k54 = (InterfaceC163217k5) objA05;
        InterfaceC163217k5 interfaceC163217k55 = new InterfaceC163217k5(fbUserSession) { // from class: X.6BC
            public final FbUserSession A00;

            {
                this.A00 = fbUserSession;
            }

            public static final C113955Wf A00(C113955Wf c113955Wf, String str) {
                if (str == null || str.length() == 0) {
                    return c113955Wf;
                }
                String string = c113955Wf.A0C;
                if (C52L.A00(null, string, 0) == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    if (string.length() > 0) {
                        AnonymousClass001.A1I(sbA0k, string);
                    }
                    sbA0k.append(str);
                    AbstractC18130li.A0A(sbA0k);
                    string = sbA0k.toString();
                    C24750yX.A0F(string);
                }
                C186288pk c186288pk = new C186288pk(C24750yX.A07(new C186318pn(C7pS.A00)), 5);
                C6FQ c6fq = new C6FQ(c113955Wf);
                C24750yX.A0G(string, 0);
                c6fq.A0C = string;
                c6fq.A01(C69U.A00, c186288pk);
                return new C113955Wf(c6fq);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
            @Override // p000X.InterfaceC163217k5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                Uri uri;
                C6FS c6fs;
                String string;
                C24750yX.A0G(interfaceC164647mX, 0);
                boolean z = interfaceC164647mX instanceof C113955Wf;
                InterfaceC164647mX interfaceC164647mX2 = interfaceC164647mX;
                if (z) {
                    interfaceC164647mX2 = interfaceC164647mX;
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341023224764781L)) {
                        C113955Wf c113955WfA00 = (C113955Wf) interfaceC164647mX;
                        C186288pk c186288pk = (C186288pk) c113955WfA00.B09(C69U.A00);
                        if (c186288pk != null) {
                            List list = (List) c186288pk.A00;
                            interfaceC164647mX2 = c113955WfA00;
                            if (list.size() <= 1) {
                                interfaceC164647mX2 = c113955WfA00;
                                if (((C186318pn) list.get(0)).A01 instanceof C139186fT) {
                                    InterfaceC21909AcT interfaceC21909AcT = (InterfaceC21909AcT) ((C186318pn) list.get(0)).A01;
                                    C24750yX.A0K(interfaceC21909AcT, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.customtemplate.standardgeneric.StandardGenericXmaCustomTemplateProps");
                                    C139186fT c139186fT = (C139186fT) interfaceC21909AcT;
                                    String str = c139186fT.A07;
                                    if (str != null) {
                                        interfaceC164647mX2 = c113955WfA00;
                                        if (str.length() == 0) {
                                            interfaceC164647mX2 = c113955WfA00;
                                            if (c139186fT.A05 == null) {
                                                C130906Du c130906Du = (C130906Du) ((C186318pn) list.get(0)).A00;
                                                if (c130906Du != null) {
                                                    try {
                                                        Uri uri2 = c130906Du.A00;
                                                        string = uri2 != null ? uri2.toString() : null;
                                                    } catch (ClassCastException unused) {
                                                        C18960nH.A0E("FallbackXmaMessageProcessor", AbstractC10760Rg.A0Z("Default CTA is not GenericXmaAction for ", (c130906Du == null || (c6fs = c130906Du.A03) == null) ? null : c6fs.actionName));
                                                        return c113955WfA00;
                                                    }
                                                }
                                                c113955WfA00 = A00(c113955WfA00, string);
                                                return c113955WfA00;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            String str2 = c113955WfA00.A0E;
                            if (str2 != null) {
                                interfaceC164647mX2 = c113955WfA00;
                                if (str2.length() == 0) {
                                    InterfaceC22064Af0 interfaceC22064Af0 = c113955WfA00.A06;
                                    interfaceC164647mX2 = c113955WfA00;
                                    if (interfaceC22064Af0 == null) {
                                        InterfaceC1519178w interfaceC1519178w = c113955WfA00.A04;
                                        interfaceC164647mX2 = c113955WfA00;
                                        if (interfaceC1519178w instanceof C130906Du) {
                                            C24750yX.A0K(interfaceC1519178w, "null cannot be cast to non-null type com.facebook.xapp.messaging.calltoaction.xma.GenericXmaAction");
                                            C130906Du c130906Du2 = (C130906Du) interfaceC1519178w;
                                            return A00(c113955WfA00, (c130906Du2 == null || (uri = c130906Du2.A00) == null) ? null : uri.toString());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return interfaceC164647mX2;
            }
        };
        InterfaceC163217k5 interfaceC163217k56 = new InterfaceC163217k5(fbUserSession) { // from class: X.6BD
            public final C273418w A00 = C273518x.A00(65574);
            public final FbUserSession A01;

            {
                this.A01 = fbUserSession;
            }

            @Override // p000X.InterfaceC163217k5
            public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                C130906Du c130906Du;
                C113955Wf c113955Wf;
                C24750yX.A0G(interfaceC164647mX, 0);
                C24750yX.A0G(c6ba2, 1);
                C24750yX.A0G(capabilities, 2);
                String str = null;
                InterfaceC1519178w interfaceC1519178w = (!(interfaceC164647mX instanceof C113955Wf) || (c113955Wf = (C113955Wf) interfaceC164647mX) == null) ? null : c113955Wf.A04;
                if (interfaceC1519178w instanceof C130906Du) {
                    c130906Du = (C130906Du) interfaceC1519178w;
                    if (c130906Du != null) {
                        str = c130906Du.A06;
                    }
                } else {
                    c130906Du = null;
                }
                if (!C24750yX.areEqual(str, "xma_ig_mention_add_to_story") || !C18N.A1X(C1CO.A03(), 72340731166988088L)) {
                    return interfaceC164647mX;
                }
                C186418px c186418px = new C186418px(new C130906Du(c130906Du.A00, null, null, null, null, c130906Du.A06), AbstractC93744aC.A0k(AbstractC93744aC.A06(this.A00), 2132035610));
                C113955Wf c113955Wf2 = (C113955Wf) interfaceC164647mX;
                C24750yX.A0G(c113955Wf2, 0);
                C6FQ c6fq = new C6FQ(c113955Wf2);
                c6fq.A05(C24750yX.A07(c186418px));
                return new C113955Wf(c6fq);
            }
        };
        InterfaceC163217k5 interfaceC163217k57 = new InterfaceC163217k5(contextA00, fbUserSession, threadKey) { // from class: X.6BE
            public final C273418w A00 = C273518x.A00(65574);
            public final Context A01;
            public final FbUserSession A02;
            public final ThreadKey A03;

            {
                this.A02 = fbUserSession;
                this.A01 = contextA00;
                this.A03 = threadKey;
            }

            @Override // p000X.InterfaceC163217k5
            public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                C113955Wf c113955Wf;
                C24750yX.A0G(interfaceC164647mX, 0);
                C24750yX.A0G(c6ba2, 1);
                C24750yX.A0G(capabilities, 2);
                InterfaceC1519178w interfaceC1519178w = (!(interfaceC164647mX instanceof C113955Wf) || (c113955Wf = (C113955Wf) interfaceC164647mX) == null) ? null : c113955Wf.A04;
                C130906Du c130906Du = interfaceC1519178w instanceof C130906Du ? (C130906Du) interfaceC1519178w : null;
                if (!((AbstractC187088rA) interfaceC164647mX).A0F) {
                    if (C24750yX.areEqual(c130906Du != null ? c130906Du.A06 : null, "xma_ig_tagged_reel_add_to_story")) {
                        C18150lk c18150lk = C0l9.A00;
                        Context context = this.A01;
                        ThreadKey threadKey2 = this.A03;
                        Uri uri = c130906Du.A00;
                        if (!c18150lk.A05(context, threadKey2, String.valueOf(uri), "IGDReelMentionXmaMessageProcessor") && C18N.A1X(C1CO.A03(), 72342603772732368L)) {
                            C130906Du c130906Du2 = new C130906Du(uri, null, null, null, null, c130906Du.A06);
                            C0M4 c0m4 = this.A00.A00;
                            C186418px c186418px = new C186418px(c130906Du2, AbstractC93744aC.A0k((Resources) c0m4.get(), 2132035610));
                            C113955Wf c113955Wf2 = (C113955Wf) interfaceC164647mX;
                            C24750yX.A0G(c113955Wf2, 0);
                            C6FQ c6fq = new C6FQ(c113955Wf2);
                            c6fq.A0C = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132035609);
                            c6fq.A05(C24750yX.A07(c186418px));
                            return new C113955Wf(c6fq);
                        }
                    }
                }
                return interfaceC164647mX;
            }
        };
        InterfaceC163217k5 interfaceC163217k58 = (InterfaceC163217k5) AbstractC272018e.A05(69086);
        C6BG c6bg = new C6BG(contextA00, C6BF.A01);
        C6BH c6bh = new C6BH(contextA00);
        final C6BK c6bk = new C6BK(c186188pa.A0E(new InterfaceC163227k6(threadKey) { // from class: X.6BI
            public final ThreadKey A00;

            {
                this.A00 = threadKey;
            }

            @Override // p000X.InterfaceC163227k6
            public void CBk(View view, String str) {
                AbstractC272018e.A05(68575);
                ThreadKey threadKey2 = this.A00;
                String str2 = Pj8.A0g.mValue;
                C24750yX.A0C(str2);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                C0K8[] c0k8Arr = ChannelJoinToInteractBottomSheetFragment.A02;
                C24750yX.A0G(interfaceC875145mA00, 0);
                ChannelJoinToInteractBottomSheetFragment channelJoinToInteractBottomSheetFragment = new ChannelJoinToInteractBottomSheetFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putLong("arg_thread_key_fbid", threadKey2.A04);
                bundleA0G.putString("arg_thread_entrypoint", str2);
                channelJoinToInteractBottomSheetFragment.setArguments(bundleA0G);
                interfaceC875145mA00.D9d(channelJoinToInteractBottomSheetFragment, "ChannelJoinToInteractBottomSheetFragment");
            }
        }));
        final C6BK c6bk2 = new C6BK(c186188pa.A0E(new C6BM(fbUserSession, threadKey, C6BL.A00(threadKey))));
        InterfaceC163217k5 interfaceC163217k59 = new InterfaceC163217k5(c6bk, c6bk2) { // from class: X.6BN
            public final InterfaceC163217k5 A00;
            public final InterfaceC163217k5 A01;

            {
                this.A01 = c6bk;
                this.A00 = c6bk2;
            }

            @Override // p000X.InterfaceC163217k5
            public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                C24750yX.A0G(interfaceC164647mX, 0);
                C24750yX.A0G(c6ba2, 1);
                C24750yX.A0G(capabilities, 2);
                C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C6E3.A00);
                InterfaceC164647mX interfaceC164647mXCjJ = ((c186248pg == null || c186248pg.A00) ? this.A00 : this.A01).CjJ(c6ba2, capabilities, interfaceC164647mX);
                if (interfaceC164647mXCjJ == null) {
                    C24750yX.A0F(interfaceC164647mXCjJ);
                }
                return interfaceC164647mXCjJ;
            }
        };
        InterfaceC163217k5 interfaceC163217k510 = new InterfaceC163217k5() { // from class: X.6BO
            public final C273418w A00 = C273518x.A00(66287);

            @Override // p000X.InterfaceC163217k5
            public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                boolean zBcV;
                C24750yX.A0G(interfaceC164647mX, 0);
                if (((AbstractC187088rA) interfaceC164647mX).A0F) {
                    if (interfaceC164647mX instanceof C113935Wc) {
                        zBcV = C5x9.A03(((C113935Wc) interfaceC164647mX).A03);
                    } else if (interfaceC164647mX instanceof C5W2) {
                        C5W2 c5w2 = (C5W2) interfaceC164647mX;
                        if (c5w2.A04 && c5w2.A00 > 0) {
                            zBcV = ((InterfaceC77103i2) this.A00.A00.get()).BcV(c5w2.A03);
                        }
                    }
                    if (zBcV) {
                        return interfaceC164647mX.A6k(C131166Fc.A00, new C131176Fd());
                    }
                }
                return interfaceC164647mX;
            }
        };
        C6BP c6bp = new C6BP();
        C6BQ c6bq = new C6BQ();
        InterfaceC163217k5 interfaceC163217k511 = (InterfaceC163217k5) objA052;
        boolean zA15 = threadKey.A15();
        if (zA15 || threadKey.A1S()) {
            final InterfaceC163217k5[] interfaceC163217k5Arr = {new C6BG(contextA00, C6BR.A00), new C6BH(contextA00), c6b6};
            interfaceC163217k5 = new InterfaceC163217k5(interfaceC163217k5Arr) { // from class: X.6BS
                public final List A00;

                {
                    List listAsList = Arrays.asList(interfaceC163217k5Arr);
                    C24750yX.A0C(listAsList);
                    if (listAsList.isEmpty()) {
                        throw AnonymousClass001.A0P("The list of message processors should not be empty.");
                    }
                    this.A00 = listAsList;
                }

                @Override // p000X.InterfaceC163217k5
                public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                    C24750yX.A0G(interfaceC164647mX, 0);
                    C24750yX.A0G(c6ba2, 1);
                    C24750yX.A0G(capabilities, 2);
                    C1298169g c1298169g = C1298169g.A00;
                    C186408pw c186408pw = (C186408pw) interfaceC164647mX.B09(c1298169g);
                    if (c186408pw == null) {
                        return interfaceC164647mX;
                    }
                    List list = this.A00;
                    InterfaceC164647mX interfaceC164647mXCjJ = (InterfaceC164647mX) c186408pw.A00;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        interfaceC164647mXCjJ = ((InterfaceC163217k5) it.next()).CjJ(c6ba2, capabilities, interfaceC164647mXCjJ);
                        C24750yX.A0C(interfaceC164647mXCjJ);
                    }
                    String str = c186408pw.A01;
                    C24750yX.A0G(interfaceC164647mXCjJ, 0);
                    C24750yX.A0G(str, 1);
                    return interfaceC164647mX.A6k(c1298169g, new C186408pw(interfaceC164647mXCjJ, str));
                }
            };
            if (zA15) {
                final ImmutableSet immutableSetA07 = ImmutableSet.A07(C6BT.class, C5WZ.class, C6BU.class, C113935Wc.class, C5W2.class, C113945We.class, C6BV.class, C113955Wf.class);
                C24750yX.A0C(immutableSetA07);
                interfaceC163217k52 = new InterfaceC163217k5(immutableSetA07) { // from class: X.6BW
                    public final ImmutableSet A00;

                    {
                        this.A00 = immutableSetA07;
                    }

                    @Override // p000X.InterfaceC163217k5
                    public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                        BTI bti;
                        C24750yX.A0G(interfaceC164647mX, 0);
                        C24750yX.A0G(capabilities, 2);
                        if (!capabilities.A00(103) || (((interfaceC164647mX instanceof C113955Wf) && (bti = ((C113955Wf) interfaceC164647mX).A03) != null && bti.A01 != null) || !this.A00.contains(interfaceC164647mX.getClass()))) {
                            return interfaceC164647mX;
                        }
                        AbstractC187598s8 abstractC187598s8A05 = ((AbstractC187088rA) interfaceC164647mX).A05();
                        abstractC187598s8A05.A01(C6EB.A00, new C186248pg(true, 4));
                        return abstractC187598s8A05.A00();
                    }
                };
            }
            boolean zA16 = threadKey.A16();
            AMH amh = !zA16 ? new AMH(fbUserSession) : null;
            if (!zA15 || threadKey.A1S() || zA16) {
                final C6BX c6bx = (C6BX) c29931Lm.get();
                final C6BY c6by = (C6BY) c29931Lm2.get();
                final Context context = contextA00;
                interfaceC163217k53 = new InterfaceC163217k5(context, fbUserSession, c6bx, threadKey, c6by) { // from class: X.6BZ
                    public final Context A00;
                    public final FbUserSession A01;
                    public final C6BX A02;
                    public final ThreadKey A03;
                    public final InterfaceC22133AgJ A04;

                    {
                        C24750yX.A0G(c6bx, 1);
                        C24750yX.A0G(c6by, 2);
                        this.A02 = c6bx;
                        this.A04 = c6by;
                        this.A03 = threadKey;
                        this.A00 = context;
                        this.A01 = fbUserSession;
                    }

                    @Override // p000X.InterfaceC163217k5
                    public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) throws Resources.NotFoundException {
                        boolean z;
                        Resources resourcesA06;
                        int i;
                        String strA0l;
                        Resources resourcesA062;
                        int i2;
                        String strA0k;
                        Integer num2;
                        C24750yX.A0G(interfaceC164647mX, 0);
                        C1299069p c1299069p = C1299069p.A00;
                        C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(c1299069p);
                        if (c130736Db == null || !(z = c130736Db.A04)) {
                            return interfaceC164647mX;
                        }
                        FbUserSession fbUserSession2 = this.A01;
                        String str = c130736Db.A02;
                        String str2 = c130736Db.A03;
                        CharSequence charSequenceA00 = AbstractC188718uw.A00(this.A00, fbUserSession2, str, str2);
                        boolean zBWl = this.A04.BWl(interfaceC164647mX);
                        int length = charSequenceA00.length();
                        CharSequence charSequence = charSequenceA00;
                        if (length == 0) {
                            C6BX c6bx2 = this.A02;
                            ThreadKey threadKey2 = this.A03;
                            if (((C113755Vh) c6bx2.A02.A00.get()).A02(interfaceC164647mX)) {
                                C130736Db c130736Db2 = (C130736Db) interfaceC164647mX.B09(c1299069p);
                                Long lA0b = (c130736Db2 == null || (num2 = c130736Db2.A01) == null) ? null : C18O.A0b(num2);
                                C273418w.A0G(c6bx2.A03);
                                C9z6.A00(threadKey2, lA0b, null);
                                strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(c6bx2.A01), 2132035523);
                            } else {
                                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                                if (abstractC187088rA.A0F) {
                                    if (interfaceC164647mX instanceof C113945We) {
                                        resourcesA062 = AbstractC93744aC.A06(c6bx2.A01);
                                        i2 = 2132024864;
                                    } else if (interfaceC164647mX instanceof C5WZ) {
                                        int size = ((C5WZ) interfaceC164647mX).A01.size();
                                        resourcesA062 = AbstractC93744aC.A06(c6bx2.A01);
                                        i2 = 2132024865;
                                        if (size > 1) {
                                            i2 = 2132024866;
                                        }
                                    } else {
                                        boolean z2 = interfaceC164647mX instanceof C113955Wf;
                                        resourcesA062 = AbstractC93744aC.A06(c6bx2.A01);
                                        i2 = 2132024863;
                                        if (z2) {
                                            i2 = 2132035525;
                                        }
                                    }
                                    strA0l = resourcesA062.getString(i2);
                                } else {
                                    C5W0 c5w0 = abstractC187088rA.A05;
                                    String str3 = c5w0.A08;
                                    if (str3 == null) {
                                        str3 = c5w0.A07;
                                        C24750yX.A0C(str3);
                                    }
                                    if (interfaceC164647mX instanceof C113945We) {
                                        resourcesA06 = AbstractC93744aC.A06(c6bx2.A01);
                                        i = 2132029891;
                                    } else if (interfaceC164647mX instanceof C5WZ) {
                                        int size2 = ((C5WZ) interfaceC164647mX).A01.size();
                                        resourcesA06 = (Resources) c6bx2.A01.A00.get();
                                        i = 2132029892;
                                        if (size2 > 1) {
                                            i = 2132029893;
                                        }
                                    } else {
                                        boolean z3 = interfaceC164647mX instanceof C113955Wf;
                                        resourcesA06 = AbstractC93744aC.A06(c6bx2.A01);
                                        i = 2132029890;
                                        if (z3) {
                                            i = 2132035529;
                                        }
                                    }
                                    strA0l = AbstractC93744aC.A0l(resourcesA06, str3, i);
                                }
                                C24750yX.A0F(strA0l);
                                strA0k = strA0l;
                            }
                            int length2 = strA0k.length();
                            charSequence = strA0k;
                            if (length2 == 0) {
                                throw AnonymousClass001.A0P("No snippet text provided");
                            }
                        }
                        Integer num3 = c130736Db.A01;
                        C24750yX.A0G(str, 4);
                        C24750yX.A0G(str2, 5);
                        return interfaceC164647mX.A6k(c1299069p, new C130736Db(charSequence, num3, str, str2, z, zBWl));
                    }
                };
            } else {
                interfaceC163217k53 = null;
            }
            final InterfaceC163217k5[] interfaceC163217k5Arr2 = {interfaceC163217k54, interfaceC163217k55, interfaceC163217k56, interfaceC163217k57, interfaceC163217k58, c6bg, c6bh, interfaceC163217k59, c6b6, interfaceC163217k510, c6bp, c6bq, interfaceC163217k511, interfaceC163217k5, interfaceC163217k52, amh, interfaceC163217k53, !zA15 ? new C130276Ba() : null, (!zA16 || threadKey.A1S()) ? new C134056Re() : null, c69k.A00(fbUserSession) ? new InterfaceC163217k5(fbUserSession, contextA00) { // from class: X.6eg
                public final Context A00;
                public final FbUserSession A01;
                public final C138766ei A02;
                public final C69K A03;

                {
                    this.A01 = fbUserSession;
                    this.A00 = contextA00;
                    AbstractC272018e.A05(68745);
                    this.A02 = new C138766ei(fbUserSession, contextA00);
                    this.A03 = (C69K) C272118f.A01(82952);
                }

                @Override // p000X.InterfaceC163217k5
                public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                    Uri uri;
                    C24750yX.A0G(interfaceC164647mX, 0);
                    C24750yX.A0G(c6ba2, 1);
                    C24750yX.A0G(capabilities, 2);
                    if (interfaceC164647mX instanceof C113955Wf) {
                        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                        if (c113955Wf.B09(C69J.A00) != null && ((Boolean) this.A02.A02.getValue()).booleanValue()) {
                            InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                            if ((interfaceC1519178w instanceof C130906Du) && (uri = ((C130906Du) interfaceC1519178w).A00) != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343608795342923L)) {
                                C130906Du c130906Du = new C130906Du(uri, null, null, null, null, "xma_view_on_fb");
                                String string = this.A00.getString(2132035606);
                                C24750yX.A0C(string);
                                C186418px c186418px = new C186418px(c130906Du, string);
                                C6FQ c6fq = new C6FQ(c113955Wf);
                                List listSingletonList = Collections.singletonList(c186418px);
                                C24750yX.A0C(listSingletonList);
                                c6fq.A05(listSingletonList);
                                return new C113955Wf(c6fq);
                            }
                        }
                    }
                    return interfaceC164647mX;
                }
            } : null};
            final InterfaceC163097jt interfaceC163097jt = new InterfaceC163097jt(fbUserSession, c6ba, interfaceC163217k5Arr2) { // from class: X.6Bb
                public final C6BA A00;
                public final C130296Bc A01;
                public final FbUserSession A02;

                {
                    this.A02 = fbUserSession;
                    this.A00 = c6ba;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int i = 0;
                    do {
                        InterfaceC163217k5 interfaceC163217k512 = interfaceC163217k5Arr2[i];
                        if (interfaceC163217k512 != null) {
                            builder.add((Object) interfaceC163217k512);
                        }
                        i++;
                    } while (i < 20);
                    ImmutableList immutableListBuild = builder.build();
                    C24750yX.A0C(immutableListBuild);
                    this.A01 = new C130296Bc(immutableListBuild);
                }

                /* JADX WARN: Removed duplicated region for block: B:41:0x010e A[Catch: all -> 0x0189, TryCatch #1 {all -> 0x0189, blocks: (B:3:0x0014, B:5:0x001f, B:6:0x0031, B:8:0x0037, B:10:0x0046, B:11:0x004c, B:13:0x0052, B:15:0x005c, B:16:0x0068, B:18:0x006e, B:19:0x0074, B:20:0x007e, B:21:0x0082, B:22:0x009d, B:23:0x00a2, B:25:0x00a6, B:26:0x00b2, B:28:0x00b8, B:29:0x00be, B:30:0x00ca, B:31:0x00ce, B:32:0x00e9, B:33:0x00ef, B:34:0x00f4, B:35:0x00f8, B:37:0x00ff, B:42:0x0110, B:44:0x011e, B:49:0x012b, B:58:0x015b, B:60:0x0165, B:62:0x0169, B:50:0x012f, B:52:0x0135, B:54:0x0139, B:56:0x013e, B:57:0x0153, B:41:0x010e), top: B:73:0x0014, inners: #0, #2 }] */
                @Override // p000X.InterfaceC163097jt
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object AGt(Object obj, Object obj2) {
                    long j;
                    C130376Bm c130376Bm;
                    String str;
                    C130386Bn c130386Bn = (C130386Bn) obj;
                    C130386Bn c130386Bn2 = (C130386Bn) obj2;
                    C24750yX.A0G(c130386Bn2, 1);
                    C02M.A05("MailboxMessagesCombiner.combine", -425705210);
                    try {
                        ImmutableList immutableListSubList = c130386Bn2.A0A;
                        C24750yX.A0C(immutableListSubList);
                        if (!immutableListSubList.isEmpty()) {
                            C130296Bc c130296Bc = this.A01;
                            C6BA c6ba2 = this.A00;
                            Capabilities capabilitiesAe2 = c130386Bn2.Ae2();
                            ImmutableList.Builder builder = ImmutableList.builder();
                            Iterator<E> it = immutableListSubList.iterator();
                            while (it.hasNext()) {
                                InterfaceC164647mX interfaceC164647mXDIr = (InterfaceC164647mX) it.next();
                                if (((AbstractC187088rA) interfaceC164647mXDIr).A03 == C5W1.A05) {
                                    C4GG it2 = c130296Bc.A00.iterator();
                                    while (it2.hasNext()) {
                                        InterfaceC163217k5 interfaceC163217k512 = (InterfaceC163217k5) it2.next();
                                        if (interfaceC164647mXDIr instanceof C7MC) {
                                            C7MC c7mc = (C7MC) interfaceC164647mXDIr;
                                            ImmutableList immutableList = c7mc.A00;
                                            ImmutableList.Builder builder2 = ImmutableList.builder();
                                            C4GG it3 = immutableList.iterator();
                                            while (it3.hasNext()) {
                                                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) it3.next();
                                                try {
                                                    builder2.add(interfaceC163217k512.CjJ(c6ba2, capabilitiesAe2, interfaceC164647mX));
                                                } catch (ClassCastException unused) {
                                                    builder2.add((Object) interfaceC164647mX);
                                                }
                                            }
                                            ImmutableList immutableListBuild = builder2.build();
                                            C24750yX.A0G(immutableListBuild, 0);
                                            C7MB c7mbA07 = c7mc.A07();
                                            c7mbA07.A06(immutableListBuild);
                                            c7mbA07.A00 = immutableListBuild;
                                            interfaceC164647mXDIr = c7mbA07.A00();
                                            C24750yX.A0K(interfaceC164647mXDIr, "null cannot be cast to non-null type C of com.facebook.xapp.messaging.threadview.model.message.AbstractCompositeMessage");
                                        }
                                        interfaceC164647mXDIr = interfaceC163217k512.CjJ(c6ba2, capabilitiesAe2, interfaceC164647mXDIr);
                                    }
                                    if (interfaceC164647mXDIr instanceof C7MC) {
                                        C7MC c7mc2 = (C7MC) interfaceC164647mXDIr;
                                        ImmutableList immutableList2 = c7mc2.A00;
                                        ImmutableList.Builder builder3 = ImmutableList.builder();
                                        C4GG it4 = immutableList2.iterator();
                                        while (it4.hasNext()) {
                                            InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) it4.next();
                                            try {
                                                builder3.add(interfaceC164647mX2.DIr(C5W1.A02));
                                            } catch (ClassCastException unused2) {
                                                builder3.add((Object) interfaceC164647mX2);
                                            }
                                        }
                                        ImmutableList immutableListBuild2 = builder3.build();
                                        C24750yX.A0G(immutableListBuild2, 0);
                                        C7MB c7mbA072 = c7mc2.A07();
                                        c7mbA072.A06(immutableListBuild2);
                                        c7mbA072.A00 = immutableListBuild2;
                                        interfaceC164647mXDIr = c7mbA072.A00();
                                        C24750yX.A0K(interfaceC164647mXDIr, "null cannot be cast to non-null type C of com.facebook.xapp.messaging.threadview.model.message.AbstractCompositeMessage");
                                    }
                                    interfaceC164647mXDIr = interfaceC164647mXDIr.DIr(C5W1.A02);
                                }
                                builder.add((Object) interfaceC164647mXDIr);
                            }
                            immutableListSubList = builder.build();
                        }
                        C130356Bk c130356Bk = new C130356Bk(c130386Bn2);
                        if (c130386Bn != null) {
                            j = c130386Bn.A02;
                            Long lValueOf = Long.valueOf(j);
                            if (j == 0 || lValueOf == null) {
                                j = c130386Bn2.A02;
                            }
                        }
                        c130356Bk.A02 = j;
                        InterfaceC22186AhF interfaceC22186AhFAwd = c130386Bn2.Awd();
                        int size = immutableListSubList.size();
                        if ((c130386Bn == null || c130386Bn.A0A.isEmpty()) && size > 10 && interfaceC22186AhFAwd != null && interfaceC22186AhFAwd.Ar7()) {
                            if ((interfaceC22186AhFAwd instanceof C130376Bm) && (c130376Bm = (C130376Bm) interfaceC22186AhFAwd) != null) {
                                interfaceC22186AhFAwd = new C130376Bm(c130376Bm.A00, c130376Bm.A01, 1, c130376Bm.A03, c130376Bm.A04, c130376Bm.A05, true);
                            }
                            c130356Bk.A01(interfaceC22186AhFAwd);
                            immutableListSubList = immutableListSubList.subList(0, 10);
                        } else {
                            c130356Bk.A01(interfaceC22186AhFAwd);
                        }
                        c130356Bk.A02(immutableListSubList);
                        C130386Bn c130386Bn3 = new C130386Bn(c130356Bk);
                        if (c130386Bn != null && (str = c130386Bn.A0D) != null) {
                            C130356Bk c130356Bk2 = new C130356Bk(c130386Bn3);
                            c130356Bk2.A0D = str;
                            if (new C130386Bn(c130356Bk2).equals(c130386Bn)) {
                                C02M.A00(2099528395);
                                return c130386Bn;
                            }
                        }
                        C02M.A00(1682075445);
                        return c130386Bn3;
                    } catch (Throwable th) {
                        C02M.A00(39940311);
                        throw th;
                    }
                }
            };
            final Set setSingleton = Collections.singleton(c6b7);
            C24750yX.A0C(setSingleton);
            return new InterfaceC163097jt(fbUserSession, interfaceC163097jt, setSingleton) { // from class: X.6Bd
                public final InterfaceC163097jt A00;
                public final Set A01;
                public final FbUserSession A02;

                {
                    this.A02 = fbUserSession;
                    this.A00 = interfaceC163097jt;
                    this.A01 = setSingleton;
                }

                @Override // p000X.InterfaceC163097jt
                public /* bridge */ /* synthetic */ Object AGt(Object obj, Object obj2) {
                    C130386Bn c130386Bn = (C130386Bn) obj2;
                    C24750yX.A0G(c130386Bn, 1);
                    Set<C6B7> set = this.A01;
                    for (C6B7 c6b72 : set) {
                        ThreadKey threadKey2 = c6b72.A02;
                        C25W.A01(null, new MessageListCombineStart(threadKey2.A0z().hashCode()));
                        C6B9 c6b9 = c6b72.A00;
                        ThreadKey threadKey3 = c6b9.A05;
                        C6B9.A01(c6b9, "MAILBOX_MESSAGE_LIST_COMBINE_START", threadKey3.A0z().hashCode(), ((C112185Nj) c6b9.A04.A00.get()).A00(threadKey3));
                        ImmutableList immutableList = c130386Bn.A0A;
                        C24750yX.A0C(immutableList);
                        Iterator it = C6B9.A00(immutableList).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            InterfaceC36410HRk interfaceC36410HRk = c6b9.A06;
                            c6b9.A00.A00.get();
                            C24750yX.A0G(C0RG.A00, 1);
                            Number number = (Number) C130896Dt.A00.get(Integer.valueOf(iIntValue));
                            AbstractC113835Vp.A00(interfaceC36410HRk, AbstractC10760Rg.A0e("mailbox_message_list_combine", "_start", '_', number != null ? number.intValue() : 1), iIntValue);
                        }
                        C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineStart(threadKey2, c130386Bn.A0D));
                    }
                    C130386Bn c130386Bn2 = (C130386Bn) this.A00.AGt(obj, c130386Bn);
                    for (C6B7 c6b73 : set) {
                        boolean z = !C24750yX.areEqual(c130386Bn2, obj);
                        ThreadKey threadKey4 = c6b73.A02;
                        C25W.A01(null, new MessageListCombineEnd(threadKey4.A0z().hashCode()));
                        C6B9 c6b92 = c6b73.A00;
                        ThreadKey threadKey5 = c6b92.A05;
                        C6B9.A01(c6b92, "MAILBOX_MESSAGE_LIST_COMBINE_END", threadKey5.A0z().hashCode(), ((C112185Nj) c6b92.A04.A00.get()).A00(threadKey5));
                        if (c130386Bn2 == null) {
                            throw C18N.A0j();
                        }
                        ImmutableList immutableList2 = c130386Bn2.A0A;
                        C24750yX.A0C(immutableList2);
                        Iterator it2 = C6B9.A00(immutableList2).iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            InterfaceC36410HRk interfaceC36410HRk2 = c6b92.A06;
                            C0M4 c0m4 = c6b92.A00.A00;
                            c0m4.get();
                            C24750yX.A0G(C0RG.A00, 1);
                            Map map = C130896Dt.A00;
                            Integer numValueOf = Integer.valueOf(iIntValue2);
                            Number number2 = (Number) map.get(numValueOf);
                            AbstractC113835Vp.A00(interfaceC36410HRk2, AbstractC10760Rg.A0e("mailbox_message_list_combine", "_end", '_', number2 != null ? number2.intValue() : 1), iIntValue2);
                            c0m4.get();
                            Number number3 = (Number) map.get(numValueOf);
                            int iIntValue3 = (number3 != null ? number3.intValue() : 1) + 1;
                            if (iIntValue3 <= 20) {
                                map.put(numValueOf, Integer.valueOf(iIntValue3));
                            }
                        }
                        C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineEnd(threadKey4, c130386Bn2.A0D, z));
                    }
                    return c130386Bn2;
                }
            };
        }
        interfaceC163217k5 = null;
        if (!threadKey.A1S() && !threadKey.A16()) {
            interfaceC163217k52 = null;
        }
        boolean zA162 = threadKey.A16();
        if (!zA162) {
        }
        if (zA15) {
            final C6BX c6bx2 = (C6BX) c29931Lm.get();
            final InterfaceC22133AgJ c6by2 = (C6BY) c29931Lm2.get();
            final Context context2 = contextA00;
            interfaceC163217k53 = new InterfaceC163217k5(context2, fbUserSession, c6bx2, threadKey, c6by2) { // from class: X.6BZ
                public final Context A00;
                public final FbUserSession A01;
                public final C6BX A02;
                public final ThreadKey A03;
                public final InterfaceC22133AgJ A04;

                {
                    C24750yX.A0G(c6bx2, 1);
                    C24750yX.A0G(c6by2, 2);
                    this.A02 = c6bx2;
                    this.A04 = c6by2;
                    this.A03 = threadKey;
                    this.A00 = context2;
                    this.A01 = fbUserSession;
                }

                @Override // p000X.InterfaceC163217k5
                public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) throws Resources.NotFoundException {
                    boolean z;
                    Resources resourcesA06;
                    int i;
                    String strA0l;
                    Resources resourcesA062;
                    int i2;
                    String strA0k;
                    Integer num2;
                    C24750yX.A0G(interfaceC164647mX, 0);
                    C1299069p c1299069p = C1299069p.A00;
                    C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(c1299069p);
                    if (c130736Db == null || !(z = c130736Db.A04)) {
                        return interfaceC164647mX;
                    }
                    FbUserSession fbUserSession2 = this.A01;
                    String str = c130736Db.A02;
                    String str2 = c130736Db.A03;
                    CharSequence charSequenceA00 = AbstractC188718uw.A00(this.A00, fbUserSession2, str, str2);
                    boolean zBWl = this.A04.BWl(interfaceC164647mX);
                    int length = charSequenceA00.length();
                    CharSequence charSequence = charSequenceA00;
                    if (length == 0) {
                        C6BX c6bx22 = this.A02;
                        ThreadKey threadKey2 = this.A03;
                        if (((C113755Vh) c6bx22.A02.A00.get()).A02(interfaceC164647mX)) {
                            C130736Db c130736Db2 = (C130736Db) interfaceC164647mX.B09(c1299069p);
                            Long lA0b = (c130736Db2 == null || (num2 = c130736Db2.A01) == null) ? null : C18O.A0b(num2);
                            C273418w.A0G(c6bx22.A03);
                            C9z6.A00(threadKey2, lA0b, null);
                            strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(c6bx22.A01), 2132035523);
                        } else {
                            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                            if (abstractC187088rA.A0F) {
                                if (interfaceC164647mX instanceof C113945We) {
                                    resourcesA062 = AbstractC93744aC.A06(c6bx22.A01);
                                    i2 = 2132024864;
                                } else if (interfaceC164647mX instanceof C5WZ) {
                                    int size = ((C5WZ) interfaceC164647mX).A01.size();
                                    resourcesA062 = AbstractC93744aC.A06(c6bx22.A01);
                                    i2 = 2132024865;
                                    if (size > 1) {
                                        i2 = 2132024866;
                                    }
                                } else {
                                    boolean z2 = interfaceC164647mX instanceof C113955Wf;
                                    resourcesA062 = AbstractC93744aC.A06(c6bx22.A01);
                                    i2 = 2132024863;
                                    if (z2) {
                                        i2 = 2132035525;
                                    }
                                }
                                strA0l = resourcesA062.getString(i2);
                            } else {
                                C5W0 c5w0 = abstractC187088rA.A05;
                                String str3 = c5w0.A08;
                                if (str3 == null) {
                                    str3 = c5w0.A07;
                                    C24750yX.A0C(str3);
                                }
                                if (interfaceC164647mX instanceof C113945We) {
                                    resourcesA06 = AbstractC93744aC.A06(c6bx22.A01);
                                    i = 2132029891;
                                } else if (interfaceC164647mX instanceof C5WZ) {
                                    int size2 = ((C5WZ) interfaceC164647mX).A01.size();
                                    resourcesA06 = (Resources) c6bx22.A01.A00.get();
                                    i = 2132029892;
                                    if (size2 > 1) {
                                        i = 2132029893;
                                    }
                                } else {
                                    boolean z3 = interfaceC164647mX instanceof C113955Wf;
                                    resourcesA06 = AbstractC93744aC.A06(c6bx22.A01);
                                    i = 2132029890;
                                    if (z3) {
                                        i = 2132035529;
                                    }
                                }
                                strA0l = AbstractC93744aC.A0l(resourcesA06, str3, i);
                            }
                            C24750yX.A0F(strA0l);
                            strA0k = strA0l;
                        }
                        int length2 = strA0k.length();
                        charSequence = strA0k;
                        if (length2 == 0) {
                            throw AnonymousClass001.A0P("No snippet text provided");
                        }
                    }
                    Integer num3 = c130736Db.A01;
                    C24750yX.A0G(str, 4);
                    C24750yX.A0G(str2, 5);
                    return interfaceC164647mX.A6k(c1299069p, new C130736Db(charSequence, num3, str, str2, z, zBWl));
                }
            };
        }
        final InterfaceC163217k5[] interfaceC163217k5Arr22 = {interfaceC163217k54, interfaceC163217k55, interfaceC163217k56, interfaceC163217k57, interfaceC163217k58, c6bg, c6bh, interfaceC163217k59, c6b6, interfaceC163217k510, c6bp, c6bq, interfaceC163217k511, interfaceC163217k5, interfaceC163217k52, amh, interfaceC163217k53, !zA15 ? new C130276Ba() : null, (!zA162 || threadKey.A1S()) ? new C134056Re() : null, c69k.A00(fbUserSession) ? new InterfaceC163217k5(fbUserSession, contextA00) { // from class: X.6eg
            public final Context A00;
            public final FbUserSession A01;
            public final C138766ei A02;
            public final C69K A03;

            {
                this.A01 = fbUserSession;
                this.A00 = contextA00;
                AbstractC272018e.A05(68745);
                this.A02 = new C138766ei(fbUserSession, contextA00);
                this.A03 = (C69K) C272118f.A01(82952);
            }

            @Override // p000X.InterfaceC163217k5
            public InterfaceC164647mX CjJ(C6BA c6ba2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                Uri uri;
                C24750yX.A0G(interfaceC164647mX, 0);
                C24750yX.A0G(c6ba2, 1);
                C24750yX.A0G(capabilities, 2);
                if (interfaceC164647mX instanceof C113955Wf) {
                    C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                    if (c113955Wf.B09(C69J.A00) != null && ((Boolean) this.A02.A02.getValue()).booleanValue()) {
                        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                        if ((interfaceC1519178w instanceof C130906Du) && (uri = ((C130906Du) interfaceC1519178w).A00) != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343608795342923L)) {
                            C130906Du c130906Du = new C130906Du(uri, null, null, null, null, "xma_view_on_fb");
                            String string = this.A00.getString(2132035606);
                            C24750yX.A0C(string);
                            C186418px c186418px = new C186418px(c130906Du, string);
                            C6FQ c6fq = new C6FQ(c113955Wf);
                            List listSingletonList = Collections.singletonList(c186418px);
                            C24750yX.A0C(listSingletonList);
                            c6fq.A05(listSingletonList);
                            return new C113955Wf(c6fq);
                        }
                    }
                }
                return interfaceC164647mX;
            }
        } : null};
        final InterfaceC163097jt interfaceC163097jt2 = new InterfaceC163097jt(fbUserSession, c6ba, interfaceC163217k5Arr22) { // from class: X.6Bb
            public final C6BA A00;
            public final C130296Bc A01;
            public final FbUserSession A02;

            {
                this.A02 = fbUserSession;
                this.A00 = c6ba;
                ImmutableList.Builder builder = ImmutableList.builder();
                int i = 0;
                do {
                    InterfaceC163217k5 interfaceC163217k512 = interfaceC163217k5Arr22[i];
                    if (interfaceC163217k512 != null) {
                        builder.add((Object) interfaceC163217k512);
                    }
                    i++;
                } while (i < 20);
                ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                this.A01 = new C130296Bc(immutableListBuild);
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x010e A[Catch: all -> 0x0189, TryCatch #1 {all -> 0x0189, blocks: (B:3:0x0014, B:5:0x001f, B:6:0x0031, B:8:0x0037, B:10:0x0046, B:11:0x004c, B:13:0x0052, B:15:0x005c, B:16:0x0068, B:18:0x006e, B:19:0x0074, B:20:0x007e, B:21:0x0082, B:22:0x009d, B:23:0x00a2, B:25:0x00a6, B:26:0x00b2, B:28:0x00b8, B:29:0x00be, B:30:0x00ca, B:31:0x00ce, B:32:0x00e9, B:33:0x00ef, B:34:0x00f4, B:35:0x00f8, B:37:0x00ff, B:42:0x0110, B:44:0x011e, B:49:0x012b, B:58:0x015b, B:60:0x0165, B:62:0x0169, B:50:0x012f, B:52:0x0135, B:54:0x0139, B:56:0x013e, B:57:0x0153, B:41:0x010e), top: B:73:0x0014, inners: #0, #2 }] */
            @Override // p000X.InterfaceC163097jt
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object AGt(Object obj, Object obj2) {
                long j;
                C130376Bm c130376Bm;
                String str;
                C130386Bn c130386Bn = (C130386Bn) obj;
                C130386Bn c130386Bn2 = (C130386Bn) obj2;
                C24750yX.A0G(c130386Bn2, 1);
                C02M.A05("MailboxMessagesCombiner.combine", -425705210);
                try {
                    ImmutableList immutableListSubList = c130386Bn2.A0A;
                    C24750yX.A0C(immutableListSubList);
                    if (!immutableListSubList.isEmpty()) {
                        C130296Bc c130296Bc = this.A01;
                        C6BA c6ba2 = this.A00;
                        Capabilities capabilitiesAe2 = c130386Bn2.Ae2();
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Iterator<E> it = immutableListSubList.iterator();
                        while (it.hasNext()) {
                            InterfaceC164647mX interfaceC164647mXDIr = (InterfaceC164647mX) it.next();
                            if (((AbstractC187088rA) interfaceC164647mXDIr).A03 == C5W1.A05) {
                                C4GG it2 = c130296Bc.A00.iterator();
                                while (it2.hasNext()) {
                                    InterfaceC163217k5 interfaceC163217k512 = (InterfaceC163217k5) it2.next();
                                    if (interfaceC164647mXDIr instanceof C7MC) {
                                        C7MC c7mc = (C7MC) interfaceC164647mXDIr;
                                        ImmutableList immutableList = c7mc.A00;
                                        ImmutableList.Builder builder2 = ImmutableList.builder();
                                        C4GG it3 = immutableList.iterator();
                                        while (it3.hasNext()) {
                                            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) it3.next();
                                            try {
                                                builder2.add(interfaceC163217k512.CjJ(c6ba2, capabilitiesAe2, interfaceC164647mX));
                                            } catch (ClassCastException unused) {
                                                builder2.add((Object) interfaceC164647mX);
                                            }
                                        }
                                        ImmutableList immutableListBuild = builder2.build();
                                        C24750yX.A0G(immutableListBuild, 0);
                                        C7MB c7mbA07 = c7mc.A07();
                                        c7mbA07.A06(immutableListBuild);
                                        c7mbA07.A00 = immutableListBuild;
                                        interfaceC164647mXDIr = c7mbA07.A00();
                                        C24750yX.A0K(interfaceC164647mXDIr, "null cannot be cast to non-null type C of com.facebook.xapp.messaging.threadview.model.message.AbstractCompositeMessage");
                                    }
                                    interfaceC164647mXDIr = interfaceC163217k512.CjJ(c6ba2, capabilitiesAe2, interfaceC164647mXDIr);
                                }
                                if (interfaceC164647mXDIr instanceof C7MC) {
                                    C7MC c7mc2 = (C7MC) interfaceC164647mXDIr;
                                    ImmutableList immutableList2 = c7mc2.A00;
                                    ImmutableList.Builder builder3 = ImmutableList.builder();
                                    C4GG it4 = immutableList2.iterator();
                                    while (it4.hasNext()) {
                                        InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) it4.next();
                                        try {
                                            builder3.add(interfaceC164647mX2.DIr(C5W1.A02));
                                        } catch (ClassCastException unused2) {
                                            builder3.add((Object) interfaceC164647mX2);
                                        }
                                    }
                                    ImmutableList immutableListBuild2 = builder3.build();
                                    C24750yX.A0G(immutableListBuild2, 0);
                                    C7MB c7mbA072 = c7mc2.A07();
                                    c7mbA072.A06(immutableListBuild2);
                                    c7mbA072.A00 = immutableListBuild2;
                                    interfaceC164647mXDIr = c7mbA072.A00();
                                    C24750yX.A0K(interfaceC164647mXDIr, "null cannot be cast to non-null type C of com.facebook.xapp.messaging.threadview.model.message.AbstractCompositeMessage");
                                }
                                interfaceC164647mXDIr = interfaceC164647mXDIr.DIr(C5W1.A02);
                            }
                            builder.add((Object) interfaceC164647mXDIr);
                        }
                        immutableListSubList = builder.build();
                    }
                    C130356Bk c130356Bk = new C130356Bk(c130386Bn2);
                    if (c130386Bn != null) {
                        j = c130386Bn.A02;
                        Long lValueOf = Long.valueOf(j);
                        if (j == 0 || lValueOf == null) {
                            j = c130386Bn2.A02;
                        }
                    }
                    c130356Bk.A02 = j;
                    InterfaceC22186AhF interfaceC22186AhFAwd = c130386Bn2.Awd();
                    int size = immutableListSubList.size();
                    if ((c130386Bn == null || c130386Bn.A0A.isEmpty()) && size > 10 && interfaceC22186AhFAwd != null && interfaceC22186AhFAwd.Ar7()) {
                        if ((interfaceC22186AhFAwd instanceof C130376Bm) && (c130376Bm = (C130376Bm) interfaceC22186AhFAwd) != null) {
                            interfaceC22186AhFAwd = new C130376Bm(c130376Bm.A00, c130376Bm.A01, 1, c130376Bm.A03, c130376Bm.A04, c130376Bm.A05, true);
                        }
                        c130356Bk.A01(interfaceC22186AhFAwd);
                        immutableListSubList = immutableListSubList.subList(0, 10);
                    } else {
                        c130356Bk.A01(interfaceC22186AhFAwd);
                    }
                    c130356Bk.A02(immutableListSubList);
                    C130386Bn c130386Bn3 = new C130386Bn(c130356Bk);
                    if (c130386Bn != null && (str = c130386Bn.A0D) != null) {
                        C130356Bk c130356Bk2 = new C130356Bk(c130386Bn3);
                        c130356Bk2.A0D = str;
                        if (new C130386Bn(c130356Bk2).equals(c130386Bn)) {
                            C02M.A00(2099528395);
                            return c130386Bn;
                        }
                    }
                    C02M.A00(1682075445);
                    return c130386Bn3;
                } catch (Throwable th) {
                    C02M.A00(39940311);
                    throw th;
                }
            }
        };
        final Set setSingleton2 = Collections.singleton(c6b7);
        C24750yX.A0C(setSingleton2);
        return new InterfaceC163097jt(fbUserSession, interfaceC163097jt2, setSingleton2) { // from class: X.6Bd
            public final InterfaceC163097jt A00;
            public final Set A01;
            public final FbUserSession A02;

            {
                this.A02 = fbUserSession;
                this.A00 = interfaceC163097jt2;
                this.A01 = setSingleton2;
            }

            @Override // p000X.InterfaceC163097jt
            public /* bridge */ /* synthetic */ Object AGt(Object obj, Object obj2) {
                C130386Bn c130386Bn = (C130386Bn) obj2;
                C24750yX.A0G(c130386Bn, 1);
                Set<C6B7> set = this.A01;
                for (C6B7 c6b72 : set) {
                    ThreadKey threadKey2 = c6b72.A02;
                    C25W.A01(null, new MessageListCombineStart(threadKey2.A0z().hashCode()));
                    C6B9 c6b9 = c6b72.A00;
                    ThreadKey threadKey3 = c6b9.A05;
                    C6B9.A01(c6b9, "MAILBOX_MESSAGE_LIST_COMBINE_START", threadKey3.A0z().hashCode(), ((C112185Nj) c6b9.A04.A00.get()).A00(threadKey3));
                    ImmutableList immutableList = c130386Bn.A0A;
                    C24750yX.A0C(immutableList);
                    Iterator it = C6B9.A00(immutableList).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        InterfaceC36410HRk interfaceC36410HRk = c6b9.A06;
                        c6b9.A00.A00.get();
                        C24750yX.A0G(C0RG.A00, 1);
                        Number number = (Number) C130896Dt.A00.get(Integer.valueOf(iIntValue));
                        AbstractC113835Vp.A00(interfaceC36410HRk, AbstractC10760Rg.A0e("mailbox_message_list_combine", "_start", '_', number != null ? number.intValue() : 1), iIntValue);
                    }
                    C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineStart(threadKey2, c130386Bn.A0D));
                }
                C130386Bn c130386Bn2 = (C130386Bn) this.A00.AGt(obj, c130386Bn);
                for (C6B7 c6b73 : set) {
                    boolean z = !C24750yX.areEqual(c130386Bn2, obj);
                    ThreadKey threadKey4 = c6b73.A02;
                    C25W.A01(null, new MessageListCombineEnd(threadKey4.A0z().hashCode()));
                    C6B9 c6b92 = c6b73.A00;
                    ThreadKey threadKey5 = c6b92.A05;
                    C6B9.A01(c6b92, "MAILBOX_MESSAGE_LIST_COMBINE_END", threadKey5.A0z().hashCode(), ((C112185Nj) c6b92.A04.A00.get()).A00(threadKey5));
                    if (c130386Bn2 == null) {
                        throw C18N.A0j();
                    }
                    ImmutableList immutableList2 = c130386Bn2.A0A;
                    C24750yX.A0C(immutableList2);
                    Iterator it2 = C6B9.A00(immutableList2).iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Number) it2.next()).intValue();
                        InterfaceC36410HRk interfaceC36410HRk2 = c6b92.A06;
                        C0M4 c0m4 = c6b92.A00.A00;
                        c0m4.get();
                        C24750yX.A0G(C0RG.A00, 1);
                        Map map = C130896Dt.A00;
                        Integer numValueOf = Integer.valueOf(iIntValue2);
                        Number number2 = (Number) map.get(numValueOf);
                        AbstractC113835Vp.A00(interfaceC36410HRk2, AbstractC10760Rg.A0e("mailbox_message_list_combine", "_end", '_', number2 != null ? number2.intValue() : 1), iIntValue2);
                        c0m4.get();
                        Number number3 = (Number) map.get(numValueOf);
                        int iIntValue3 = (number3 != null ? number3.intValue() : 1) + 1;
                        if (iIntValue3 <= 20) {
                            map.put(numValueOf, Integer.valueOf(iIntValue3));
                        }
                    }
                    C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineEnd(threadKey4, c130386Bn2.A0D, z));
                }
                return c130386Bn2;
            }
        };
    }

    @Override // p000X.InterfaceC164377m3
    public /* bridge */ /* synthetic */ InterfaceC163977lN Aid(ThreadKey threadKey) {
        return ((C112095Na) AbstractC29061Hl.A06(this.A00, 68019)).A00(this.A01);
    }
}
