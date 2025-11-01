package com.facebook.presence.note.msys.mutator;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NoteBubbleStyleSerialized;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.presentation.models.NotePresentationSerialized;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC165637oT;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass214;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28997Dkn;
import p000X.C2C2;
import p000X.C31740Erf;
import p000X.C31765EsF;
import p000X.C31769EsM;
import p000X.C32308FAk;
import p000X.C32309FAl;
import p000X.C32310FAm;
import p000X.C32311FAn;
import p000X.C35646Gwv;
import p000X.C36168HHh;
import p000X.C476027o;
import p000X.C59109TiM;
import p000X.C5I4;
import p000X.C5I5;
import p000X.C5RU;
import p000X.C79363mS;
import p000X.EnumC32444FKl;
import p000X.EnumC81683qh;
import p000X.GGL;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.U0P;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MsysNotesMutator {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x029a  */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.FAn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.FAm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(EnumC81683qh enumC81683qh, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        List listA1R;
        String strA01;
        C31765EsF c31765EsF;
        MsysNotesMutator msysNotesMutator;
        C0AY c0ay;
        C0AY c0ay2;
        C31740Erf c31740Erf2 = c31740Erf;
        if (C28997Dkn.A00(7, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay3 = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AnonymousClass214 anonymousClass214 = (AnonymousClass214) C273418w.A0D(this.A00);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("setNote(");
            anonymousClass214.A02("MsysNotesMutator", AnonymousClass001.A0a(c31740Erf2, sbA0k), new Object[0]);
            C476027o c476027o = (C476027o) C273418w.A0D(this.A02);
            String str2 = c31740Erf2.A0F;
            long seconds = TimeUnit.MILLISECONDS.toSeconds(c31740Erf2.A00);
            Long l = new Long(-1L);
            int i3 = notesAudienceControlType.value;
            int i4 = c31740Erf2.A02.value;
            Long l2 = c31740Erf2.A07;
            String str3 = c31740Erf2.A0E;
            String str4 = c31740Erf2.A0C;
            Long l3 = c31740Erf2.A09;
            String str5 = c31740Erf2.A0D;
            String str6 = c31740Erf2.A0B;
            Integer num = c31740Erf2.A06;
            boolean z = c31740Erf2.A0I;
            List<MentionData> list = c31740Erf2.A0H;
            if (list != null) {
                listA1R = AnonymousClass177.A1R(list);
                for (MentionData mentionData : list) {
                    listA1R.add(AbstractC165637oT.A0z("length", Long.valueOf(mentionData.A01), C18N.A17("user_id", Long.valueOf(mentionData.A02)), C18N.A17("start_position", C18N.A0l(mentionData.A00))));
                }
            } else {
                listA1R = C17700kr.A00;
            }
            Integer num2 = new Integer((int) enumC81683qh.mValue);
            GIFMetadata gIFMetadata = c31740Erf2.A01;
            Map mapA00 = gIFMetadata != null ? gIFMetadata.A00() : null;
            List list2 = c31740Erf2.A0G;
            if (list2 == null) {
                list2 = C17700kr.A00;
            }
            Long lA00 = c31740Erf2.A00();
            String str7 = c31740Erf2.A0A;
            Boolean bool = c31740Erf2.A05;
            Long l4 = c31740Erf2.A08;
            NotePresentation notePresentation = c31740Erf2.A03;
            String strA012 = null;
            if (notePresentation != null) {
                try {
                    NotePresentationDecoration notePresentationDecoration = notePresentation.A01;
                    C31769EsM c31769EsMA00 = notePresentationDecoration != null ? notePresentationDecoration.A00() : null;
                    NotePresentationDecoration notePresentationDecoration2 = notePresentation.A02;
                    List listA1I = AbstractC16250gj.A1I(c31769EsMA00, notePresentationDecoration2 != null ? notePresentationDecoration2.A00() : null);
                    C5I5 c5i5 = C5I4.A03;
                    NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
                    Integer num3 = noteBubbleStyle.A01;
                    if (num3 == null || (strA01 = GGL.A01(num3.intValue())) == null) {
                        strA01 = "";
                    }
                    List list3 = noteBubbleStyle.A02;
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list3);
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayListA1S.add(GGL.A01(C18P.A08(it)));
                    }
                    Integer num4 = noteBubbleStyle.A00;
                    if (num4 == null) {
                        num4 = null;
                    }
                    NoteBubbleStyleSerialized noteBubbleStyleSerialized = new NoteBubbleStyleSerialized();
                    noteBubbleStyleSerialized.A01 = strA01;
                    noteBubbleStyleSerialized.A02 = arrayListA1S;
                    noteBubbleStyleSerialized.A00 = num4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : listA1I) {
                        EnumC32444FKl enumC32444FKl = ((C31769EsM) obj).A00;
                        if (enumC32444FKl == EnumC32444FKl.A04 || enumC32444FKl == EnumC32444FKl.A02) {
                            arrayListA0t.add(obj);
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj2 : listA1I) {
                        if (((C31769EsM) obj2).A00 == EnumC32444FKl.A03) {
                            arrayListA0t2.add(obj2);
                        }
                    }
                    NoteUserProfileStyle noteUserProfileStyle = notePresentation.A03;
                    if (noteUserProfileStyle != null) {
                        List list4 = noteUserProfileStyle.A00;
                        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list4);
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            arrayListA1S2.add(GGL.A01(C18P.A08(it2)));
                        }
                        c31765EsF = new C31765EsF();
                        c31765EsF.A00 = arrayListA1S2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c31765EsF = null;
                    }
                    NotePresentationSerialized notePresentationSerialized = new NotePresentationSerialized();
                    notePresentationSerialized.A00 = noteBubbleStyleSerialized;
                    notePresentationSerialized.A02 = arrayListA0t;
                    notePresentationSerialized.A03 = arrayListA0t2;
                    notePresentationSerialized.A01 = c31765EsF;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    strA012 = c5i5.A01(notePresentationSerialized, C36168HHh.A00);
                } catch (C79363mS unused) {
                }
            }
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A01).A00("1146995536308986");
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c476027o, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C59109TiM(mailboxFutureImplA042, mailboxFutureImplA04, privacyContextA00, c476027o, false, bool, l, l2, l3, num, num2, lA00, l4, str2, str, str3, str4, str5, str6, str7, strA012, listA1R, list2, mapA00, i3, i4, seconds, z), false);
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = c31740Erf2;
            c28997Dkn.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA042, c28997Dkn);
            c0ay = c0ay3;
            if (objA00 != c0ay3) {
                msysNotesMutator = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c31740Erf2 = (C31740Erf) c28997Dkn.A02;
        msysNotesMutator = (MsysNotesMutator) c28997Dkn.A01;
        C0AX.A01(objA00);
        int i5 = ((C5RU) objA00).A00;
        AnonymousClass214 anonymousClass2142 = (AnonymousClass214) C273418w.A0D(msysNotesMutator.A00);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("setStatus(");
        sbA0k2.append(c31740Erf2);
        sbA0k2.append(") worked? ");
        anonymousClass2142.A02("MsysNotesMutator", AbstractC93734aB.A1A(sbA0k2, i5), new Object[0]);
        if (i5 == 0) {
            ?? c32310FAm = new C32310FAm();
            c32310FAm.A00 = c31740Erf2;
            c0ay2 = c32310FAm;
        } else {
            C24750yX.A0G(c31740Erf2, 1);
            ?? c32311FAn = new C32311FAn();
            c32311FAn.A01 = c31740Erf2;
            c32311FAn.A00 = null;
            c0ay2 = c32311FAn;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0ay = c0ay2;
        return c0ay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg, long j) {
        U0P u0p;
        C32309FAl c32309FAl;
        long j2 = j;
        if (U0P.A00(3, interfaceC09350Kg)) {
            u0p = (U0P) interfaceC09350Kg;
            int i = u0p.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0p.A00 = i - Integer.MIN_VALUE;
            } else {
                u0p = new U0P(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = u0p.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = u0p.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((AnonymousClass214) C273418w.A0D(this.A00)).A02("MsysNotesMutator", AbstractC10760Rg.A0S("deleteNote(", ')', j2), new Object[0]);
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A02);
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A01).A00("1146995536308986");
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35646Gwv(31, j2, privacyContextA00, mailboxFeatureA0Z, mailboxFutureImplA04), false);
            u0p.A01 = j;
            u0p.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, u0p);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j2 = u0p.A01;
            C0AX.A01(objA00);
        }
        if (AnonymousClass001.A1U(objA00)) {
            C32308FAk c32308FAk = new C32308FAk();
            c32308FAk.A00 = j2;
            c32309FAl = c32308FAk;
        } else {
            C32309FAl c32309FAl2 = new C32309FAl();
            c32309FAl2.A00 = j2;
            c32309FAl2.A01 = null;
            c32309FAl = c32309FAl2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32309FAl;
    }
}
