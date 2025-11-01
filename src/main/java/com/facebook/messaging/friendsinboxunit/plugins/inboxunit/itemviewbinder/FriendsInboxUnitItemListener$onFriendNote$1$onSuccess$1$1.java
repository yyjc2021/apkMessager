package com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC26554Cfc;
import p000X.AbstractC29061Hl;
import p000X.AbstractC70513Li;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C2QR;
import p000X.C36130HFu;
import p000X.C51R;
import p000X.C78453ki;
import p000X.C84p;
import p000X.EB7;
import p000X.EnumC131656Hr;
import p000X.EnumC51172Oe;
import p000X.EnumC56827SXp;
import p000X.EnumC81683qh;
import p000X.InterfaceC09350Kg;
import p000X.RunnableC28856Dht;

@DebugMetadata(m488c = "com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder.FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1", m489f = "FriendsInboxUnitItemListener.kt", i = {}, m490l = {367}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $hasActiveStory;
    public final /* synthetic */ C78453ki $item;
    public final /* synthetic */ EnumC81683qh $msgrNoteEntryPoint;
    public final /* synthetic */ Note $note;
    public final /* synthetic */ C0M4 $notesLogger;
    public final /* synthetic */ EnumC56827SXp $notificationType;
    public final /* synthetic */ ThreadKey $threadKey;
    public Object L$0;
    public int label;
    public final /* synthetic */ C2QR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1(EnumC56827SXp enumC56827SXp, EnumC81683qh enumC81683qh, C0M4 c0m4, C2QR c2qr, ThreadKey threadKey, C78453ki c78453ki, Note note, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = c2qr;
        this.$msgrNoteEntryPoint = enumC81683qh;
        this.$notificationType = enumC56827SXp;
        this.$item = c78453ki;
        this.$hasActiveStory = z;
        this.$threadKey = threadKey;
        this.$note = note;
        this.$notesLogger = c0m4;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C2QR c2qr = this.this$0;
        EnumC81683qh enumC81683qh = this.$msgrNoteEntryPoint;
        EnumC56827SXp enumC56827SXp = this.$notificationType;
        C78453ki c78453ki = this.$item;
        boolean z = this.$hasActiveStory;
        return new FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1(enumC56827SXp, enumC81683qh, this.$notesLogger, c2qr, this.$threadKey, c78453ki, this.$note, interfaceC09350Kg, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C2QR c2qr;
        Object next;
        Note note;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            EB7 eb7 = (EB7) AbstractC29061Hl.A06(this.this$0.A03, 65623);
            c2qr = this.this$0;
            this.L$0 = c2qr;
            this.label = 1;
            obj = eb7.ATl(this);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            c2qr = (C2QR) this.L$0;
            C0AX.A01(obj);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : (List) obj) {
            NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) obj2;
            if (!AbstractC22356AkH.A1Y(c2qr.A03, noteWithUserInfo.A01.A17) && (note = noteWithUserInfo.A00) != null && AbstractC22359AkK.A1W(note)) {
                arrayListA0t.add(obj2);
            }
        }
        ImmutableList immutableList = c2qr.A0N.A04;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (((C78453ki) next2).A03() != null) {
                arrayListA0t2.add(next2);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            User userA04 = ((C78453ki) it2.next()).A04();
            arrayListA1R.add(userA04 != null ? userA04.A17 : null);
        }
        List listA0s = AbstractC12100Xa.A0s(arrayListA0t, new C36130HFu(AbstractC12100Xa.A0j(arrayListA1R), 1));
        if (!listA0s.isEmpty()) {
            Note note2 = this.$note;
            Iterator it3 = listA0s.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (C24750yX.areEqual(String.valueOf(((NoteWithUserInfo) next).A00.A05), String.valueOf(note2.A05))) {
                    break;
                }
            }
            NoteWithUserInfo noteWithUserInfo2 = (NoteWithUserInfo) next;
            if (noteWithUserInfo2 != null || (noteWithUserInfo2 = (NoteWithUserInfo) AbstractC12100Xa.A0V(listA0s)) != null) {
                EnumC131656Hr enumC131656HrA00 = C2QR.A00(this.$msgrNoteEntryPoint);
                EnumC56827SXp enumC56827SXp = this.$notificationType;
                EnumC51172Oe enumC51172OeBJY = this.$item.A08.BJY();
                C24750yX.A0C(enumC51172OeBJY);
                C78453ki c78453ki = this.$item;
                C2QR.A01(this.this$0).A06(new RunnableC28856Dht(this.$notesLogger, this.this$0, this.$item, AbstractC26554Cfc.A00(this.$threadKey, noteWithUserInfo2.A00, new NoteViewerDataModel(enumC131656HrA00, enumC56827SXp, C84p.A00(c78453ki, C51R.A8B, AbstractC70513Li.A00(this.this$0.A03, c78453ki)), enumC51172OeBJY, this.$item.AxD().A02, this.$hasActiveStory), noteWithUserInfo2.A01, listA0s)));
            }
        }
        return C0Es.A00;
    }
}
