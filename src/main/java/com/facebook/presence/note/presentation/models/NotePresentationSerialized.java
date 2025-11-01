package com.facebook.presence.note.presentation.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC12100Xa;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C31765EsF;
import p000X.C31769EsM;
import p000X.C36167HHg;
import p000X.C36168HHh;
import p000X.C47R;
import p000X.EnumC32445FKm;
import p000X.GGL;

@Serializable
/* loaded from: classes7.dex */
public final class NotePresentationSerialized extends C0JW {
    public static final C47R[] A04;
    public static final Companion Companion = new Companion();
    public NoteBubbleStyleSerialized A00;
    public C31765EsF A01;
    public List A02;
    public List A03;

    public final class Companion {
        public final C47R serializer() {
            return C36168HHh.A00;
        }
    }

    static {
        C36167HHg c36167HHg = C36167HHg.A00;
        A04 = new C47R[]{null, new C2WP(c36167HHg), new C2WP(c36167HHg), null};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0087  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NotePresentation A00() {
        C31769EsM c31769EsM;
        C31769EsM c31769EsM2;
        ?? A0t;
        Integer num;
        ?? A0t2;
        Object next;
        Object next2;
        List list = this.A02;
        NoteUserProfileStyle noteUserProfileStyle = null;
        if (list != null) {
            Iterable iterable = this.A03;
            if (iterable == null) {
                iterable = C17700kr.A00;
            }
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterable, list);
            Iterator it = arrayListA0e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((C31769EsM) next).A01 == EnumC32445FKm.A02) {
                    break;
                }
            }
            c31769EsM = (C31769EsM) next;
            Iterator it2 = arrayListA0e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (((C31769EsM) next2).A01 == EnumC32445FKm.A03) {
                    break;
                }
            }
            c31769EsM2 = (C31769EsM) next2;
        } else {
            c31769EsM = null;
            c31769EsM2 = null;
        }
        NoteBubbleStyleSerialized noteBubbleStyleSerialized = this.A00;
        String str = noteBubbleStyleSerialized.A01;
        Integer numA00 = str != null ? GGL.A00(str) : null;
        List list2 = noteBubbleStyleSerialized.A02;
        if (list2 != null) {
            A0t = AnonymousClass001.A0t();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Integer numA002 = GGL.A00(AnonymousClass001.A0h(it3));
                if (numA002 != null) {
                    A0t.add(numA002);
                }
            }
        } else {
            A0t = C17700kr.A00;
        }
        Integer num2 = noteBubbleStyleSerialized.A00;
        if (num2 != null) {
            num = C0RG.A00(4)[num2.intValue()];
            if (num == null) {
                num = C0RG.A00;
            }
        }
        NoteBubbleStyle noteBubbleStyle = new NoteBubbleStyle(numA00, num, A0t);
        NotePresentationDecoration notePresentationDecorationA00 = c31769EsM != null ? c31769EsM.A00() : null;
        NotePresentationDecoration notePresentationDecorationA002 = c31769EsM2 != null ? c31769EsM2.A00() : null;
        C31765EsF c31765EsF = this.A01;
        if (c31765EsF != null) {
            List list3 = c31765EsF.A00;
            if (list3 != null) {
                A0t2 = AnonymousClass001.A0t();
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    Integer numA003 = GGL.A00(AnonymousClass001.A0h(it4));
                    if (numA003 != null) {
                        A0t2.add(numA003);
                    }
                }
            } else {
                A0t2 = C17700kr.A00;
            }
            noteUserProfileStyle = new NoteUserProfileStyle(A0t2);
        }
        return new NotePresentation(noteBubbleStyle, notePresentationDecorationA00, notePresentationDecorationA002, noteUserProfileStyle);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePresentationSerialized) {
                NotePresentationSerialized notePresentationSerialized = (NotePresentationSerialized) obj;
                if (!C24750yX.areEqual(this.A00, notePresentationSerialized.A00) || !C24750yX.areEqual(this.A02, notePresentationSerialized.A02) || !C24750yX.areEqual(this.A03, notePresentationSerialized.A03) || !C24750yX.areEqual(this.A01, notePresentationSerialized.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A00) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
