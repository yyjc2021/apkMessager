package com.facebook.presence.note.loader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.tray.plugins.loader.ainotes.TrayAiNotesLoaderImpl;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C03S;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CP;
import p000X.C1CR;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C32B;
import p000X.C32C;
import p000X.C35811gf;
import p000X.C35881gm;
import p000X.C3HU;
import p000X.C56662gH;
import p000X.C56682gM;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17960lN;

/* loaded from: classes2.dex */
public final class AiNotesLoader {
    public Context A00;
    public FbUserSession A01;
    public C56662gH A02;
    public C273418w A03;
    public C3HU A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0176  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AiNotesLoader aiNotesLoader, InterfaceC09350Kg interfaceC09350Kg) throws NumberFormatException {
        C28995Dkl c28995Dkl;
        ?? A0t;
        String strA0l;
        AiNotesLoader aiNotesLoader2 = aiNotesLoader;
        if (C28995Dkl.A00(35, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(aiNotesLoader2, interfaceC09350Kg, 35);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (aiNotesLoader2.A04 != null && aiNotesLoader2.A01 != null) {
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                graphQlQueryParamSet.A03("short_note_length_enabled");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C32C.class, null, "MessengerAiNotesQuery", null, "fbandroid", null, -1053319170, 0, 3187223889L, 3187223889L, false, true));
                FbUserSession fbUserSession = aiNotesLoader2.A01;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                SettableFuture settableFutureA06 = C1O9.A02(fbUserSession).A06(c84793wtA0F);
                c28995Dkl.A01 = aiNotesLoader2;
                c28995Dkl.A00 = 1;
                objA00 = C5L7.A00(settableFutureA06, c28995Dkl);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        aiNotesLoader2 = (AiNotesLoader) c28995Dkl.A01;
        C0AX.A01(objA00);
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 != null) {
            ImmutableList immutableListA0c = ht4.A0c(-2137661129, C32B.class, -569189344);
            C24750yX.A0C(immutableListA0c);
            A0t = AnonymousClass001.A0t();
            Iterator it = immutableListA0c.iterator();
            while (it.hasNext()) {
                HT4 ht42 = (HT4) it.next();
                C24750yX.A0F(ht42);
                String strA0t = ht42.A0t(2129224840);
                if (strA0t != null) {
                    long j = Long.parseLong(strA0t);
                    String strA0t2 = ht42.A0t(-1383249261);
                    if (strA0t2 != null && (strA0l = ht42.A0l()) != null) {
                        String strA0t3 = ht42.A0t(-754157268);
                        if (strA0t3 == null) {
                            strA0t3 = "";
                        }
                        String strA0t4 = ht42.A0t(1932333101);
                        Long lA0c = strA0t4 != null ? C18O.A0c(strA0t4) : null;
                        String strA0t5 = ht42.A0t(767170141);
                        if (strA0t5 != null) {
                            long j2 = Long.parseLong(strA0t5);
                            float intValue = ht42.getIntValue(-1702528437);
                            double doubleValue = ht42.getDoubleValue(2097290132);
                            boolean booleanValue = ht42.getBooleanValue(-280628971);
                            Note note = new Note(null, null, NoteTypeEnum.A07, null, C18N.A0Y("default_emoji"), Capabilities.A02, lA0c, strA0t3, "", "", "", "", "", C17700kr.A00, doubleValue, intValue, j, Long.parseLong(strA0t2), j2, ht42.getIntValue(689095611), 0L, 0L, 0L, 0L, booleanValue, false, false, false, false);
                            PicSquareUrlWithSize picSquareUrlWithSize = new PicSquareUrlWithSize(aiNotesLoader2.A02.A01(), ht42.A0t(2140787348));
                            C1CP c1cp = new C1CP();
                            c1cp.A04(strA0t2);
                            c1cp.A0v = strA0l;
                            c1cp.A0h = new PicSquare(picSquareUrlWithSize, null, null);
                            c1cp.A0P = C1CR.A03;
                            A0t.add(new NoteWithUserInfo(note, new User(c1cp)));
                        }
                    }
                }
            }
        } else {
            A0t = C17700kr.A00;
        }
        C3HU c3hu = aiNotesLoader2.A04;
        if (c3hu != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : A0t) {
                if (((NoteWithUserInfo) obj).A00.A03((InterfaceC17960lN) C273418w.A0D(aiNotesLoader2.A03))) {
                    arrayListA0t.add(obj);
                }
            }
            int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA0t, 10));
            if (iA00 < 16) {
                iA00 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                linkedHashMap.put(new Long(((NoteWithUserInfo) next).A00.A06), next);
            }
            TrayAiNotesLoaderImpl trayAiNotesLoaderImpl = c3hu.A01;
            C56682gM c56682gM = (C56682gM) C273418w.A0D(trayAiNotesLoaderImpl.A03);
            ImmutableMap immutableMap = trayAiNotesLoaderImpl.A00;
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMap);
            C24750yX.A0C(immutableMapCopyOf);
            c56682gM.A05(immutableMap, immutableMapCopyOf);
            C35881gm c35881gm = c3hu.A00;
            List listA0m = AbstractC12100Xa.A0m(linkedHashMap.values());
            ArrayList arrayListA1S = AnonymousClass177.A1S(listA0m);
            Iterator it3 = listA0m.iterator();
            while (it3.hasNext()) {
                C35811gf.A03(arrayListA1S, it3);
            }
            c35881gm.A00(arrayListA1S, "AINOTES");
            ImmutableMap immutableMapCopyOf2 = ImmutableMap.copyOf((Map) linkedHashMap);
            C24750yX.A0C(immutableMapCopyOf2);
            trayAiNotesLoaderImpl.A00 = immutableMapCopyOf2;
        }
        return C0Es.A00;
    }
}
