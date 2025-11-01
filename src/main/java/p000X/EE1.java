package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class EE1 {
    public final C273418w A00 = AbstractC165607oQ.A0N();
    public final C273418w A01 = C273518x.A00(65608);

    public static final MontageBucketPreview A00(AnonymousClass644 anonymousClass644, User user) {
        Object obj = null;
        if (anonymousClass644 == null) {
            return null;
        }
        ImmutableList immutableList = anonymousClass644.A00.A00;
        C24750yX.A0B(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(user.A0n, ((MontageBucketPreview) next).A06)) {
                obj = next;
                break;
            }
        }
        return (MontageBucketPreview) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList A01(FbUserSession fbUserSession, C44811xz c44811xz, EDp eDp, EDS eds, AnonymousClass644 anonymousClass644, MigColorScheme migColorScheme, List list, boolean z) {
        ImmutableMap immutableMapBuild;
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItemA03;
        EnumC32461FLd enumC32461FLd;
        InterfaceC163557ke interfaceC163557keA00;
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItemA02;
        Context context;
        EnumC32461FLd enumC32461FLd2;
        C18O.A1O(fbUserSession, 0, migColorScheme);
        if (eds != null) {
            ImmutableList immutableList = eds.A00;
            if (!immutableList.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableMap immutableMap = eds.A01;
                if (list == null) {
                    immutableMapBuild = RegularImmutableMap.A03;
                } else {
                    ImmutableMap.Builder builderA15 = ECF.A15();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Note note = (Note) it.next();
                        builderA15.put(String.valueOf(note.A06), note);
                    }
                    immutableMapBuild = builderA15.build();
                }
                C24750yX.A0C(immutableMapBuild);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                int size = immutableList.size();
                for (int i = 0; i < size; i++) {
                    Entity entity = (Entity) immutableList.get(i);
                    EnumC82923sw enumC82923sw = entity.A00;
                    int iOrdinal = enumC82923sw == null ? -1 : enumC82923sw.ordinal();
                    if (iOrdinal == 0) {
                        User user = entity.A02;
                        if (user == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str = eds.A02;
                        Long l = immutableMap != null ? (Long) immutableMap.get(user.A17) : null;
                        Note note2 = (Note) immutableMapBuild.get(user.A17);
                        String strA00 = user.A0a.A00();
                        if (strA00 != null && !AbstractC18130li.A0Q(strA00)) {
                            if (user.A0X == C1CR.A0D) {
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1427));
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.Beo();
                                }
                            } else {
                                C36551hx c36551hx = (C36551hx) AbstractC272018e.A05(16669);
                                C46M c46m = (C46M) C273418w.A0D(this.A01);
                                UserKey userKey = user.A0n;
                                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) c46m;
                                Long lAvK = defaultPresenceManager.AvK(userKey);
                                Long lValueOf = lAvK == null ? null : Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(Math.abs(C273418w.A00(defaultPresenceManager.A0M) - lAvK.longValue())));
                                long jA0B = AbstractC22358AkJ.A0B(user);
                                if (z) {
                                    if (str == null) {
                                        str = "";
                                    }
                                    unifiedPresenceViewLoggerItemA03 = c36551hx.A03(note2, user);
                                    enumC32461FLd = EnumC32461FLd.A05;
                                } else {
                                    if (str == null) {
                                        str = "";
                                    }
                                    unifiedPresenceViewLoggerItemA03 = c36551hx.A03(note2, user);
                                    enumC32461FLd = EnumC32461FLd.A02;
                                }
                                EJ2 ej2 = new EJ2(enumC32461FLd, unifiedPresenceViewLoggerItemA03, l, lValueOf, str, "", "", i, 1, jA0B);
                                String strA02 = (note2 == null || !note2.A03(C18P.A0P())) ? null : note2.A02(AbstractC93744aC.A06(this.A00));
                                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                                c1083656wA0c.A00 = AbstractC165607oQ.A06(userKey);
                                AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                                C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
                                EnumC51172Oe enumC51172Oe = l != null ? EnumC51172Oe.A0a : EnumC51172Oe.A01;
                                MontageBucketPreview montageBucketPreviewA00 = A00(anonymousClass644, user);
                                anonymousClass572.A03(c36571hz.A0T(user, enumC51172Oe, ((C2P2) C1C7.A02(null, fbUserSession, 68047)).A00(montageBucketPreviewA00) ? (montageBucketPreviewA00 == null || !montageBucketPreviewA00.A0B) ? C0RG.A0C : C0RG.A01 : C0RG.A00));
                                anonymousClass572.A02(migColorScheme);
                                c1083656wA0c.A03 = new C5CZ(anonymousClass572.A00(), new EJI(eDp, this, ej2, anonymousClass644, user));
                                c1083656wA0c.A08(strA00);
                                c1083656wA0c.A07(strA02);
                                c1083656wA0c.A0A = strA00;
                                c1083656wA0c.A05(migColorScheme);
                                Gv3 gv3 = new Gv3(5, ej2, eDp, user);
                                EJJ ejj = new EJJ(0, eDp, ej2, user);
                                c1083656wA0c.A04 = gv3;
                                c1083656wA0c.A05 = ejj;
                                c1083656wA0c.A02(C5E8.A01.A00(fbUserSession, c44811xz, ej2));
                                interfaceC163557keA00 = c1083656wA0c.A00();
                                if (interfaceC163557keA00 != null) {
                                    builder2.add((Object) interfaceC163557keA00);
                                }
                            }
                        }
                    } else if (iOrdinal != 1) {
                        continue;
                    } else {
                        GroupPresenceInfo groupPresenceInfo = entity.A01;
                        if (groupPresenceInfo == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str2 = eds.A02;
                        C272118f.A01(99552);
                        ThreadSummary threadSummary = groupPresenceInfo.A00;
                        C36551hx c36551hx2 = (C36551hx) AbstractC272018e.A05(16669);
                        long jA0w = threadSummary.A0i.A0w();
                        if (z) {
                            if (str2 == null) {
                                str2 = "";
                            }
                            unifiedPresenceViewLoggerItemA02 = c36551hx2.A02(fbUserSession, threadSummary);
                            context = null;
                            enumC32461FLd2 = EnumC32461FLd.A05;
                        } else {
                            if (str2 == null) {
                                str2 = "";
                            }
                            unifiedPresenceViewLoggerItemA02 = c36551hx2.A02(fbUserSession, threadSummary);
                            context = null;
                            enumC32461FLd2 = EnumC32461FLd.A02;
                        }
                        EJ2 ej22 = new EJ2(enumC32461FLd2, unifiedPresenceViewLoggerItemA02, context, context, str2, "", "", i, 1, jA0w);
                        C1083656w c1083656w = new C1083656w();
                        c1083656w.A00 = r8.hashCode();
                        c1083656w.A08 = ((C36571hz) C1C7.A02(context, fbUserSession, 16670)).A0P(threadSummary);
                        c1083656w.A03(EJL.A00(fbUserSession, threadSummary));
                        ImmutableList immutableListM410of = groupPresenceInfo.A01;
                        if (immutableListM410of == null) {
                            immutableListM410of = ImmutableList.m410of();
                        }
                        c1083656w.A07(((C51222Ok) C1C7.A02(context, fbUserSession, 16783)).A01(immutableListM410of));
                        C5TN c5tnA04 = ((C5TM) C1C7.A02(context, fbUserSession, 65584)).A04(threadSummary);
                        c1083656w.A0A = c5tnA04 != null ? c5tnA04.A03 : null;
                        c1083656w.A05(migColorScheme);
                        c1083656w.A04 = new Gv3(4, eDp, ej22, threadSummary);
                        c1083656w.A02(C5E8.A01.A00(fbUserSession, c44811xz, ej22));
                        interfaceC163557keA00 = c1083656w.A00();
                        C24750yX.A0C(interfaceC163557keA00);
                        builder2.add((Object) interfaceC163557keA00);
                    }
                }
                return ECI.A0k(builder, builder2.build());
            }
        }
        return C18N.A0c();
    }
}
