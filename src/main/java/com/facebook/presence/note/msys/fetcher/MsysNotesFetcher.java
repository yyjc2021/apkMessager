package com.facebook.presence.note.msys.fetcher;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationSerialized;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29061Hl;
import p000X.AbstractC56632gB;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass214;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1CP;
import p000X.C1CR;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28997Dkn;
import p000X.C2C2;
import p000X.C35791gc;
import p000X.C36168HHh;
import p000X.C476027o;
import p000X.C47R;
import p000X.C48272Au;
import p000X.C56235Ryj;
import p000X.C56241Ryq;
import p000X.C56245Ryu;
import p000X.C56622g9;
import p000X.C56662gH;
import p000X.C56672gK;
import p000X.C5I4;
import p000X.C5I5;
import p000X.C63662uS;
import p000X.C79363mS;
import p000X.C79943nU;
import p000X.ECS;
import p000X.EnumC27841Bf;
import p000X.HIY;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC77103i2;
import p000X.InterfaceExecutorC879147r;
import p000X.S1Q;

/* loaded from: classes2.dex */
public final class MsysNotesFetcher {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final FbUserSession A07;

    public MsysNotesFetcher(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A00 = C273518x.A00(131160);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66117);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65710);
        this.A04 = C273318u.A00(68418);
        this.A01 = C273518x.A00(16824);
        this.A05 = C273518x.A00(68574);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 83218);
    }

    public static final GIFMetadata A00(Integer num, Integer num2, String str) {
        if (str == null || num == null || num2 == null) {
            return null;
        }
        LruCache lruCache = C0C4.A00;
        Uri uri = Uri.parse(str);
        C24750yX.A0C(uri);
        return new GIFMetadata(uri, num.intValue(), num2.intValue());
    }

    private final Note A01(GIFMetadata gIFMetadata, NoteTypeEnum noteTypeEnum, Boolean bool, Long l, String str, String str2, String str3, String str4, String str5, List list, int i, long j, long j2, long j3, long j4, boolean z) {
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        List list2 = list;
        if (str == null || j4 <= C273418w.A00(this.A00) || noteTypeEnum == null) {
            return null;
        }
        NoteTypeEnum noteTypeEnum2 = (AbstractC56632gB.A00(noteTypeEnum) && (str2 == null || str3 == null)) ? NoteTypeEnum.A07 : noteTypeEnum;
        BasicEmoji basicEmojiA0Y = C18N.A0Y("default_emoji");
        Long lValueOf = Long.valueOf(j3);
        if (str2 == null) {
            str6 = "";
        }
        if (str3 == null) {
            str7 = "";
        }
        if (str4 == null) {
            str8 = "";
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (list == null) {
            list2 = C17700kr.A00;
        }
        return new Note(gIFMetadata, null, noteTypeEnum2, A04(noteTypeEnum, str5, str), basicEmojiA0Y, Capabilities.A02, lValueOf, str, "", str6, str7, str8, "", list2, 0.0d, 0.0f, j, j2, j4, 0L, 0L, 0L, jLongValue, 0L, false, false, zBooleanValue, AnonymousClass001.A1P(i, 20), z);
    }

    public static final NoteTypeEnum A02(Integer num) {
        for (NoteTypeEnum noteTypeEnum : NoteTypeEnum.values()) {
            int i = noteTypeEnum.value;
            if (num != null && i == num.intValue()) {
                return noteTypeEnum;
            }
        }
        return null;
    }

    private final NoteWithUserInfo A03(GIFMetadata gIFMetadata, NoteTypeEnum noteTypeEnum, Boolean bool, Double d, Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, double d2, int i, long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3) {
        String str11 = str;
        String str12 = str5;
        String str13 = str6;
        String str14 = str7;
        String str15 = str8;
        String str16 = str9;
        List list2 = list;
        if ((str == null && noteTypeEnum != NoteTypeEnum.A02) || ((str2 == null && str3 == null) || str4 == null || j4 <= ((InterfaceC17960lN) this.A00.A00.get()).now() || noteTypeEnum == null)) {
            return null;
        }
        NoteTypeEnum noteTypeEnum2 = (AbstractC56632gB.A00(noteTypeEnum) && (str6 == null || str7 == null || str9 == null)) ? NoteTypeEnum.A07 : noteTypeEnum;
        if (str == null) {
            str11 = "";
        }
        BasicEmoji basicEmoji = new BasicEmoji("default_emoji");
        Long lValueOf = Long.valueOf(j3);
        float f = (float) d2;
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        if (str5 == null) {
            str12 = "";
        }
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        if (str6 == null) {
            str13 = "";
        }
        if (str7 == null) {
            str14 = "";
        }
        if (str8 == null) {
            str15 = "";
        }
        long jLongValue2 = l3 != null ? l3.longValue() : 0L;
        if (str9 == null) {
            str16 = "";
        }
        long jLongValue3 = l4 != null ? l4.longValue() : 0L;
        long jLongValue4 = l5 != null ? l5.longValue() : 0L;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (list == null) {
            list2 = C17700kr.A00;
        }
        Note note = new Note(gIFMetadata, null, noteTypeEnum2, A04(noteTypeEnum, str10, str11), basicEmoji, Capabilities.A01.A03(new long[]{j6}), lValueOf, str11, str12, str13, str14, str15, str16, list2, dDoubleValue, f, j, j2, j4, j5, jLongValue, jLongValue2, jLongValue3, jLongValue4, z, z2, zBooleanValue, i == 20, z3);
        PicSquareUrlWithSize picSquareUrlWithSize = new PicSquareUrlWithSize(((C56662gH) this.A01.A00.get()).A02(50), str4);
        C1CP c1cp = new C1CP();
        c1cp.A01(EnumC27841Bf.FACEBOOK, String.valueOf(j2));
        c1cp.A0v = str2;
        c1cp.A0h = new PicSquare(picSquareUrlWithSize, null, null);
        c1cp.A0P = C1CR.A03;
        if (str3 != null) {
            c1cp.A0w = str3;
        }
        if (l != null) {
            c1cp.A0F = l.longValue();
        }
        return new NoteWithUserInfo(note, new User(c1cp));
    }

    private final NotePresentation A04(NoteTypeEnum noteTypeEnum, String str, String str2) {
        NotePresentation notePresentationA00 = null;
        if (noteTypeEnum == NoteTypeEnum.A03) {
            C0M4 c0m4 = this.A04.A00;
            c0m4.get();
            FbUserSession fbUserSession = this.A07;
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378183585768871459L)) {
                c0m4.get();
                if (C35791gc.A05(fbUserSession, true)) {
                    C79943nU c79943nU = C79943nU.A00;
                    List listAlg = ((InterfaceC77103i2) C272118f.A01(66287)).Alg(str2);
                    return new NotePresentation(new NoteBubbleStyle(null, C0RG.A00, c79943nU.A03((Emoji) listAlg.get(0))), null, null, new NoteUserProfileStyle(C79943nU.A01(listAlg)));
                }
            }
        }
        if (str != null && str.length() != 0) {
            C273418w.A0G(this.A04);
            if (C18N.A1X(C1CO.A03(), 2378183585768871459L)) {
                try {
                    C5I5 c5i5 = C5I4.A03;
                    C47R[] c47rArr = NotePresentationSerialized.A04;
                    Object objA00 = c5i5.A00(str, C36168HHh.A00);
                    C24750yX.A0K(objA00, "null cannot be cast to non-null type com.facebook.presence.note.presentation.models.NotePresentationSerialized");
                    notePresentationA00 = ((NotePresentationSerialized) objA00).A00();
                    return notePresentationA00;
                } catch (C79363mS e) {
                    ((AnonymousClass214) C273418w.A0D(this.A02)).A02("MsysNoteFetcher", AnonymousClass001.A0Z(e, "Loading presentation data failed: ", AnonymousClass001.A0k()), new Object[0]);
                    return notePresentationA00;
                }
            }
        }
        return null;
    }

    public static final LinkedHashMap A05(C56622g9 c56622g9) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int count = c56622g9.mResultSet.getCount();
        for (int i = 0; i < count; i++) {
            NoteMentionEntry noteMentionEntry = new NoteMentionEntry(c56622g9.mResultSet.getLong(i, 1), c56622g9.mResultSet.getLong(i, 2), c56622g9.mResultSet.getLong(i, 3));
            Long lValueOf = Long.valueOf(c56622g9.mResultSet.getLong(i, 0));
            Object arrayList = linkedHashMap.get(lValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList);
            }
            ((List) arrayList).add(noteMentionEntry);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x00ef, code lost:
    
        if (r1 == r3) goto L187;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x045e A[Catch: all -> 0x04e7, TryCatch #1 {all -> 0x04e7, blocks: (B:248:0x0451, B:250:0x045e, B:252:0x0462, B:264:0x0488, B:265:0x048c, B:267:0x0492), top: B:291:0x0451 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x046b A[EDGE_INSN: B:256:0x046b->B:257:0x046c BREAK  A[LOOP:6: B:265:0x048c->B:303:?]] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0471  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg) {
        C63662uS c63662uS;
        MailboxFutureImpl mailboxFutureImpl;
        MsysNotesFetcher msysNotesFetcher;
        ECS ecs;
        ArrayList arrayList;
        C56672gK c56672gK;
        ArrayList<Note> arrayList2;
        int size;
        Map map;
        boolean z;
        int readHoldCount;
        if (interfaceC09350Kg instanceof C63662uS) {
            c63662uS = (C63662uS) interfaceC09350Kg;
            int i = c63662uS.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c63662uS.label = i - Integer.MIN_VALUE;
            } else {
                c63662uS = new C63662uS(this, interfaceC09350Kg);
            }
        }
        Object objA00 = c63662uS.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c63662uS.label;
        C56622g9 c56622g9 = null;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((AnonymousClass214) this.A02.A00.get()).A02("MsysNoteFetcher", "fetchNotes()", new Object[0]);
            this.A04.A00.get();
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342964549985650L);
            MailboxFeature mailboxFeature = (MailboxFeature) this.A06.A00.get();
            PrivacyContext privacyContextA00 = ((C48272Au) this.A05.A00.get()).A00("1146995536308986");
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            if (zAc4) {
                mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C56235Ryj(12, mailboxFeature, mailboxFutureImpl, privacyContextA00))) {
                    mailboxFutureImpl.cancel(false);
                }
                c63662uS.L$0 = this;
                c63662uS.label = 1;
            } else {
                mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C56235Ryj(11, mailboxFeature, mailboxFutureImpl, privacyContextA00))) {
                    mailboxFutureImpl.cancel(false);
                }
                c63662uS.L$0 = this;
                c63662uS.label = 2;
            }
            objA00 = C2C2.A00(mailboxFutureImpl, c63662uS);
            if (objA00 != c0ay) {
                msysNotesFetcher = this;
            }
            return c0ay;
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            ecs = (ECS) c63662uS.L$1;
            msysNotesFetcher = (MsysNotesFetcher) c63662uS.L$0;
            C0AX.A01(objA00);
            c56622g9 = (C56622g9) ((MailboxNullable) objA00).value;
            if (c56622g9 == null) {
                throw AnonymousClass001.A0T("Received null mentions result from msys");
            }
            msysNotesFetcher.A04.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342964549985650L)) {
                C24750yX.A0K(ecs, "null cannot be cast to non-null type com.facebook.messengerstatuscqljava.RichStatusForAllUsers");
                Map mapA05 = c56622g9 != null ? A05(c56622g9) : C05A.A0E();
                arrayList = new ArrayList();
                int count = ecs.mResultSet.getCount();
                for (int i3 = 0; i3 < count; i3++) {
                    String string = ecs.mResultSet.getString(i3, 25);
                    Long nullableLong = ecs.mResultSet.getNullableLong(i3, 27);
                    Integer numValueOf = nullableLong != null ? Integer.valueOf((int) nullableLong.longValue()) : null;
                    Long nullableLong2 = ecs.mResultSet.getNullableLong(i3, 26);
                    GIFMetadata gIFMetadataA00 = A00(numValueOf, nullableLong2 != null ? Integer.valueOf((int) nullableLong2.longValue()) : null, string);
                    long j = ecs.mResultSet.getLong(i3, 0);
                    long j2 = ecs.mResultSet.getLong(i3, 1);
                    String string2 = ecs.mResultSet.getString(i3, 2);
                    long j3 = ecs.mResultSet.getLong(i3, 4);
                    long j4 = ecs.mResultSet.getLong(i3, 5);
                    boolean z2 = ecs.mResultSet.getBoolean(i3, 9);
                    boolean z3 = ecs.mResultSet.getBoolean(i3, 10);
                    long j5 = ecs.mResultSet.getLong(i3, 8);
                    double d = ecs.mResultSet.getDouble(i3, 7);
                    String string3 = ecs.mResultSet.getString(i3, 33);
                    String string4 = ecs.mResultSet.getString(i3, 34);
                    String string5 = ecs.mResultSet.getString(i3, 35);
                    Long nullableLong3 = ecs.mResultSet.getNullableLong(i3, 36);
                    Double nullableDouble = ecs.mResultSet.getNullableDouble(i3, 11);
                    String string6 = ecs.mResultSet.getString(i3, 12);
                    NoteTypeEnum noteTypeEnumA02 = A02(ecs.mResultSet.getNullableInteger(i3, 13));
                    Long nullableLong4 = ecs.mResultSet.getNullableLong(i3, 14);
                    String string7 = ecs.mResultSet.getString(i3, 15);
                    String string8 = ecs.mResultSet.getString(i3, 16);
                    String string9 = ecs.mResultSet.getString(i3, 32);
                    Long nullableLong5 = ecs.mResultSet.getNullableLong(i3, 17);
                    String string10 = ecs.mResultSet.getString(i3, 18);
                    Long nullableLong6 = ecs.mResultSet.getNullableLong(i3, 19);
                    Long nullableLong7 = ecs.mResultSet.getNullableLong(i3, 20);
                    Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(i3, 21);
                    List list = (List) mapA05.get(Long.valueOf(ecs.mResultSet.getLong(i3, 0)));
                    int integer = ecs.mResultSet.getInteger(i3, 23);
                    Long nullableLong8 = ecs.mResultSet.getNullableLong(i3, 24);
                    NoteWithUserInfo noteWithUserInfoA03 = msysNotesFetcher.A03(gIFMetadataA00, noteTypeEnumA02, nullableBoolean, nullableDouble, nullableLong3, nullableLong4, nullableLong5, nullableLong6, nullableLong7, string2, string3, string4, string5, string6, string7, string8, string9, string10, ecs.mResultSet.getString(i3, 31), list, d, integer, j, j2, j3, j4, j5, nullableLong8 != null ? nullableLong8.longValue() : 0L, z2, z3, ecs.mResultSet.getBoolean(i3, 22));
                    if (noteWithUserInfoA03 != null) {
                        arrayList.add(noteWithUserInfoA03);
                    }
                }
                c56672gK = (C56672gK) msysNotesFetcher.A03.A00.get();
                arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((NoteWithUserInfo) it.next()).A00);
                }
            } else {
                C24750yX.A0K(ecs, "null cannot be cast to non-null type com.facebook.messengerstatuscqljava.RichStatusForAllUsersOptimized");
                Map mapA052 = c56622g9 != null ? A05(c56622g9) : C05A.A0E();
                arrayList = new ArrayList();
                int count2 = ecs.mResultSet.getCount();
                for (int i4 = 0; i4 < count2; i4++) {
                    String string11 = ecs.mResultSet.getString(i4, 25);
                    Long nullableLong9 = ecs.mResultSet.getNullableLong(i4, 27);
                    Integer numValueOf2 = nullableLong9 != null ? Integer.valueOf((int) nullableLong9.longValue()) : null;
                    Long nullableLong10 = ecs.mResultSet.getNullableLong(i4, 26);
                    GIFMetadata gIFMetadataA002 = A00(numValueOf2, nullableLong10 != null ? Integer.valueOf((int) nullableLong10.longValue()) : null, string11);
                    long j6 = ecs.mResultSet.getLong(i4, 0);
                    long j7 = ecs.mResultSet.getLong(i4, 1);
                    String string12 = ecs.mResultSet.getString(i4, 2);
                    long j8 = ecs.mResultSet.getLong(i4, 4);
                    long j9 = ecs.mResultSet.getLong(i4, 5);
                    boolean z4 = ecs.mResultSet.getBoolean(i4, 9);
                    boolean z5 = ecs.mResultSet.getBoolean(i4, 10);
                    long j10 = ecs.mResultSet.getLong(i4, 8);
                    double d2 = ecs.mResultSet.getDouble(i4, 7);
                    String string13 = ecs.mResultSet.getString(i4, 33);
                    String string14 = ecs.mResultSet.getString(i4, 34);
                    String string15 = ecs.mResultSet.getString(i4, 35);
                    Long nullableLong11 = ecs.mResultSet.getNullableLong(i4, 36);
                    Double nullableDouble2 = ecs.mResultSet.getNullableDouble(i4, 11);
                    String string16 = ecs.mResultSet.getString(i4, 12);
                    NoteTypeEnum noteTypeEnumA022 = A02(ecs.mResultSet.getNullableInteger(i4, 13));
                    Long nullableLong12 = ecs.mResultSet.getNullableLong(i4, 14);
                    String string17 = ecs.mResultSet.getString(i4, 15);
                    String string18 = ecs.mResultSet.getString(i4, 16);
                    String string19 = ecs.mResultSet.getString(i4, 32);
                    Long nullableLong13 = ecs.mResultSet.getNullableLong(i4, 17);
                    String string20 = ecs.mResultSet.getString(i4, 18);
                    Long nullableLong14 = ecs.mResultSet.getNullableLong(i4, 19);
                    Long nullableLong15 = ecs.mResultSet.getNullableLong(i4, 20);
                    Boolean nullableBoolean2 = ecs.mResultSet.getNullableBoolean(i4, 21);
                    List list2 = (List) mapA052.get(Long.valueOf(ecs.mResultSet.getLong(i4, 0)));
                    int integer2 = ecs.mResultSet.getInteger(i4, 23);
                    Long nullableLong16 = ecs.mResultSet.getNullableLong(i4, 24);
                    NoteWithUserInfo noteWithUserInfoA032 = msysNotesFetcher.A03(gIFMetadataA002, noteTypeEnumA022, nullableBoolean2, nullableDouble2, nullableLong11, nullableLong12, nullableLong13, nullableLong14, nullableLong15, string12, string13, string14, string15, string16, string17, string18, string19, string20, ecs.mResultSet.getString(i4, 31), list2, d2, integer2, j6, j7, j8, j9, j10, nullableLong16 != null ? nullableLong16.longValue() : 0L, z4, z5, ecs.mResultSet.getBoolean(i4, 22));
                    if (noteWithUserInfoA032 != null) {
                        arrayList.add(noteWithUserInfoA032);
                    }
                }
                c56672gK = (C56672gK) msysNotesFetcher.A03.A00.get();
                arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((NoteWithUserInfo) it2.next()).A00);
                }
            }
            ReentrantReadWriteLock reentrantReadWriteLock = c56672gK.A01;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            lock.lock();
            try {
                size = arrayList2.size();
                map = c56672gK.A00;
                int i5 = 0;
                if (size != map.size()) {
                    z = true;
                    break;
                }
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    for (Note note : arrayList2) {
                        if (!C24750yX.areEqual(map.get(Long.valueOf(note.A06)), note)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                        readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                        for (int i6 = 0; i6 < readHoldCount; i6++) {
                            lock2.unlock();
                        }
                    } else {
                        readHoldCount = 0;
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    try {
                        map.clear();
                        for (Note note2 : arrayList2) {
                            map.put(Long.valueOf(note2.A06), note2);
                        }
                    } finally {
                        while (i5 < readHoldCount) {
                            lock2.lock();
                            i5++;
                        }
                        writeLock.unlock();
                    }
                }
                return arrayList;
            } finally {
                lock.unlock();
            }
        }
        msysNotesFetcher = (MsysNotesFetcher) c63662uS.L$0;
        C0AX.A01(objA00);
        ecs = (ECS) ((MailboxNullable) objA00).value;
        if (ecs == null) {
            throw AnonymousClass001.A0T("Received null result from msys");
        }
        if (ecs.mResultSet.getCount() > 0) {
            MailboxFutureImpl mailboxFutureImplA00 = ((C476027o) msysNotesFetcher.A06.A00.get()).A00(((C48272Au) msysNotesFetcher.A05.A00.get()).A00("1146995536308986"));
            c63662uS.L$0 = msysNotesFetcher;
            c63662uS.L$1 = ecs;
            c63662uS.label = 3;
            objA00 = C2C2.A00(mailboxFutureImplA00, c63662uS);
        }
        msysNotesFetcher.A04.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342964549985650L)) {
        }
        ReentrantReadWriteLock reentrantReadWriteLock2 = c56672gK.A01;
        ReentrantReadWriteLock.ReadLock lock3 = reentrantReadWriteLock2.readLock();
        lock3.lock();
        size = arrayList2.size();
        map = c56672gK.A00;
        int i52 = 0;
        if (size != map.size()) {
        }
        if (z) {
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0187, code lost:
    
        if (r9 == r3) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(InterfaceC09350Kg interfaceC09350Kg, long j) {
        HIY hiy;
        MsysNotesFetcher msysNotesFetcher;
        ECS ecs;
        C56622g9 c56622g9;
        long j2 = j;
        if (HIY.A00(3, interfaceC09350Kg)) {
            hiy = (HIY) interfaceC09350Kg;
            int i = hiy.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiy.A00 = i - Integer.MIN_VALUE;
            } else {
                hiy = new HIY(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = hiy.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = hiy.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((AnonymousClass214) C273418w.A0D(this.A02)).A02("MsysNoteFetcher", AbstractC10760Rg.A0S("fetchNote(", ')', j2), new Object[0]);
            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A06);
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) new Long(j2));
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (!interfaceExecutorC879147rA0P.CtE(new C56241Ryq(5, mailboxFeature, mailboxFutureImplA042, immutableListM411of, mailboxFutureImplA04))) {
                mailboxFutureImplA04.cancel(false);
                mailboxFutureImplA042.cancel(false);
            }
            hiy.A02 = this;
            hiy.A01 = j2;
            hiy.A00 = 1;
            if (C2C2.A00(mailboxFutureImplA042, hiy) != c0ay) {
                msysNotesFetcher = this;
            }
            return c0ay;
        }
        if (i2 == 1) {
            j2 = hiy.A01;
            msysNotesFetcher = (MsysNotesFetcher) hiy.A02;
            C0AX.A01(objA00);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                ecs = (ECS) hiy.A03;
                msysNotesFetcher = (MsysNotesFetcher) hiy.A02;
                C0AX.A01(objA00);
                c56622g9 = (C56622g9) ((MailboxNullable) objA00).value;
                if (c56622g9 != null) {
                    throw AnonymousClass001.A0T("Received null mentions result from msys");
                }
                LinkedHashMap linkedHashMapA05 = A05(c56622g9);
                String string = ecs.mResultSet.getString(0, 21);
                Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                Integer numValueOf = nullableLong != null ? Integer.valueOf((int) nullableLong.longValue()) : null;
                Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 23);
                GIFMetadata gIFMetadataA00 = A00(numValueOf, nullableLong2 != null ? Integer.valueOf((int) nullableLong2.longValue()) : null, string);
                long j3 = ecs.mResultSet.getLong(0, 0);
                long j4 = ecs.mResultSet.getLong(0, 1);
                String string2 = ecs.mResultSet.getString(0, 2);
                long j5 = ecs.mResultSet.getLong(0, 4);
                long j6 = ecs.mResultSet.getLong(0, 5);
                return msysNotesFetcher.A01(gIFMetadataA00, A02(ecs.mResultSet.getNullableInteger(0, 31)), ecs.mResultSet.getNullableBoolean(0, 19), ecs.mResultSet.getNullableLong(0, 16), string2, ecs.mResultSet.getString(0, 12), ecs.mResultSet.getString(0, 13), ecs.mResultSet.getString(0, 30), ecs.mResultSet.getString(0, 29), (List) linkedHashMapA05.get(Long.valueOf(ecs.mResultSet.getLong(0, 0))), ecs.mResultSet.getInteger(0, 20), j3, j4, j5, j6, ecs.mResultSet.getBoolean(0, 25));
            }
            msysNotesFetcher = (MsysNotesFetcher) hiy.A02;
            C0AX.A01(objA00);
            ecs = (ECS) ((MailboxNullable) objA00).value;
            if (ecs == null) {
                throw AnonymousClass001.A0T("Received null result from msys");
            }
            if (C18N.A04(ecs) == 0) {
                return null;
            }
            MailboxFutureImpl mailboxFutureImplA00 = ((C476027o) C273418w.A0D(msysNotesFetcher.A06)).A00(((C48272Au) C273418w.A0D(msysNotesFetcher.A05)).A00("1146995536308986"));
            hiy.A02 = msysNotesFetcher;
            hiy.A03 = ecs;
            hiy.A00 = 3;
            objA00 = C2C2.A00(mailboxFutureImplA00, hiy);
            if (objA00 == c0ay) {
                return c0ay;
            }
            c56622g9 = (C56622g9) ((MailboxNullable) objA00).value;
            if (c56622g9 != null) {
            }
        }
        MailboxFeature mailboxFeature2 = (MailboxFeature) C273418w.A0D(msysNotesFetcher.A06);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rARm, new C56245Ryu(15, j2, mailboxFeature2, mailboxFutureImplA043), false);
        hiy.A02 = msysNotesFetcher;
        hiy.A00 = 2;
        objA00 = C2C2.A00(mailboxFutureImplA043, hiy);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C28997Dkn c28997Dkn;
        MsysNotesFetcher msysNotesFetcher;
        ECS ecs;
        C56622g9 c56622g9;
        if (C28997Dkn.A00(6, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 6);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((AnonymousClass214) C273418w.A0D(this.A02)).A02("MsysNoteFetcher", AbstractC10760Rg.A0S("fetchNoteForOwner(", ')', j), new Object[0]);
            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A06);
            PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A05)).A00("1146995536308986");
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new S1Q(3, j, mailboxFeature, privacyContextA00, mailboxFutureImplA04), false);
            c28997Dkn.A01 = this;
            c28997Dkn.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
            msysNotesFetcher = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                ecs = (ECS) c28997Dkn.A02;
                msysNotesFetcher = (MsysNotesFetcher) c28997Dkn.A01;
                C0AX.A01(objA00);
                c56622g9 = (C56622g9) ((MailboxNullable) objA00).value;
                if (c56622g9 != null) {
                    throw AnonymousClass001.A0T("Received null mentions result from msys");
                }
                LinkedHashMap linkedHashMapA05 = A05(c56622g9);
                String string = ecs.mResultSet.getString(0, 21);
                Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                Integer numValueOf = nullableLong != null ? Integer.valueOf((int) nullableLong.longValue()) : null;
                Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 23);
                GIFMetadata gIFMetadataA00 = A00(numValueOf, nullableLong2 != null ? Integer.valueOf((int) nullableLong2.longValue()) : null, string);
                long j2 = ecs.mResultSet.getLong(0, 0);
                long j3 = ecs.mResultSet.getLong(0, 1);
                String string2 = ecs.mResultSet.getString(0, 2);
                long j4 = ecs.mResultSet.getLong(0, 4);
                long j5 = ecs.mResultSet.getLong(0, 5);
                return msysNotesFetcher.A01(gIFMetadataA00, A02(ecs.mResultSet.getNullableInteger(0, 31)), ecs.mResultSet.getNullableBoolean(0, 19), ecs.mResultSet.getNullableLong(0, 16), string2, ecs.mResultSet.getString(0, 12), ecs.mResultSet.getString(0, 13), ecs.mResultSet.getString(0, 30), ecs.mResultSet.getString(0, 29), (List) linkedHashMapA05.get(Long.valueOf(ecs.mResultSet.getLong(0, 0))), ecs.mResultSet.getInteger(0, 20), j2, j3, j4, j5, ecs.mResultSet.getBoolean(0, 25));
            }
            msysNotesFetcher = (MsysNotesFetcher) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        ecs = (ECS) ((MailboxNullable) objA00).value;
        if (ecs == null) {
            throw AnonymousClass001.A0T("Received null result from msys");
        }
        if (C18N.A04(ecs) == 0) {
            return null;
        }
        MailboxFutureImpl mailboxFutureImplA00 = ((C476027o) C273418w.A0D(msysNotesFetcher.A06)).A00(((C48272Au) C273418w.A0D(msysNotesFetcher.A05)).A00("1146995536308986"));
        c28997Dkn.A01 = msysNotesFetcher;
        c28997Dkn.A02 = ecs;
        c28997Dkn.A00 = 2;
        objA00 = C2C2.A00(mailboxFutureImplA00, c28997Dkn);
        if (objA00 == c0ay) {
            return c0ay;
        }
        c56622g9 = (C56622g9) ((MailboxNullable) objA00).value;
        if (c56622g9 != null) {
        }
    }
}
