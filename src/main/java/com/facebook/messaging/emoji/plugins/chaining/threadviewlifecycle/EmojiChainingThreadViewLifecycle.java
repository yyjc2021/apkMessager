package com.facebook.messaging.emoji.plugins.chaining.threadviewlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import p000X.AbstractC187008qz;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC77253iK;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0K4;
import p000X.C142136ks;
import p000X.C178098Yy;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2A7;
import p000X.C2A9;
import p000X.C34172GAp;
import p000X.C34343GJa;
import p000X.C62112rg;
import p000X.C8WP;
import p000X.EAJ;
import p000X.ECK;
import p000X.ESP;
import p000X.FUY;
import p000X.InterfaceC1519378y;
import p000X.InterfaceC164967n3;
import p000X.InterfaceC22329Ajq;

/* loaded from: classes7.dex */
public final class EmojiChainingThreadViewLifecycle {
    public Context A00;
    public FbUserSession A01;
    public AbstractC90674Kz A02;
    public C273418w A03;
    public C273418w A04;
    public EAJ A05;
    public InterfaceC164967n3 A06;
    public InterfaceC1519378y A07;
    public C0K4 A08;
    public boolean A09;

    public static final int A00(ImmutableList immutableList) {
        ListIterator listIterator = immutableList.listIterator(immutableList.size());
        while (listIterator.hasPrevious()) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) listIterator.previous();
            AbstractC93754aD.A1J(interfaceC22329Ajq);
            if (interfaceC22329Ajq instanceof C181488gO) {
                C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                if (c181488gO.A00() == C2A9.A0N || c181488gO.A00() == C2A9.A0M) {
                    return listIterator.nextIndex();
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d A[EDGE_INSN: B:64:0x014d->B:59:0x014d BREAK  A[LOOP:0: B:19:0x006e->B:65:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[LOOP:0: B:19:0x006e->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(ImmutableList immutableList, ImmutableList immutableList2) {
        ImmutableList immutableListA0c;
        ESP esp;
        ThreadSummary threadSummary = this.A07.AiQ().A03;
        if (threadSummary == null) {
            return;
        }
        boolean z = this.A09;
        FbUserSession fbUserSession = this.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 49551);
        if (this.A09 && !((C142136ks) C273418w.A0D(c273418wA02)).A00(threadSummary)) {
            this.A09 = false;
            return;
        }
        ImmutableList immutableListReverse = immutableList2.reverse();
        C24750yX.A0F(immutableListReverse);
        int iA00 = A00(immutableListReverse);
        if (iA00 == -1) {
            return;
        }
        InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) AbstractC93744aC.A0g(immutableListReverse, iA00);
        C34343GJa c34343GJa = C34343GJa.A00;
        if (!c34343GJa.A00(this.A05, interfaceC22329Ajq)) {
            return;
        }
        int iA002 = A00(immutableList);
        if (iA002 != -1 && interfaceC22329Ajq.Bat((InterfaceC22329Ajq) AbstractC93744aC.A0g(immutableList, iA002))) {
            return;
        }
        EAJ eaj = this.A05;
        Object objA0D = C273418w.A0D(this.A04);
        int i = iA00;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22360AkL.A1O(eaj, objA0D);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA09 = 0;
        while (i >= 0) {
            InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) immutableListReverse.get(i);
            C24750yX.A0F(interfaceC22329Ajq2);
            if (c34343GJa.A00(eaj, interfaceC22329Ajq2)) {
                C181488gO c181488gO = (C181488gO) interfaceC22329Ajq2;
                C24750yX.A0G(c181488gO, 0);
                Message message = c181488gO.A03;
                if (message != null) {
                    String str = message.A1q;
                    if (str == null) {
                        str = message.A1f;
                    }
                    if (str == null) {
                        break;
                    }
                    boolean zA0B = C2A7.A0B(fbUserSession, ((C181488gO) interfaceC22329Ajq2).A03);
                    FUY fuy = new FUY();
                    fuy.A00 = i;
                    fuy.A01 = zA0B;
                    iA09 = ECK.A09(fuy, arrayListA0t, iA09);
                    i--;
                    if (iA09 < 30) {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                if (!(interfaceC22329Ajq2 instanceof C8WP) && !(interfaceC22329Ajq2 instanceof C178098Yy)) {
                    break;
                }
                i--;
                if (iA09 < 30) {
                }
            }
            if (immutableListA0c.isEmpty()) {
                InterfaceC22329Ajq interfaceC22329Ajq3 = (InterfaceC22329Ajq) AbstractC93744aC.A0g(immutableListReverse, iA00);
                if (!this.A09 && (interfaceC22329Ajq3 instanceof C181488gO)) {
                    C181488gO c181488gO2 = (C181488gO) interfaceC22329Ajq3;
                    if (c181488gO2.A0a) {
                        Message message2 = c181488gO2.A03;
                        C24750yX.A0B(message2);
                        String str2 = this.A05.BJM().AiP().A02;
                        C273418w.A0G(this.A03);
                        C24750yX.A0G(this.A01, 0);
                        ThreadKey threadKey = message2.A0V;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_emoji_chain_trigger");
                        if (c62112rgA0A.isSampled()) {
                            if (threadKey != null) {
                                esp = new ESP();
                                AbstractC93764aE.A0s(esp, threadKey, C18O.A0g(threadKey));
                                AbstractC22352AkD.A1A(AbstractC77253iK.A00(threadKey), esp);
                            } else {
                                esp = null;
                            }
                            C24750yX.A0K(esp, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.structs.MessengerEmojiChainTriggerThreadImpl");
                            c62112rgA0A.A7h(esp, "thread");
                            String str3 = message2.A1q;
                            c62112rgA0A.A6X("offline_threading_id", str3 != null ? C18O.A0c(str3) : null);
                            c62112rgA0A.A7f("emoji", str2);
                            c62112rgA0A.Beo();
                        }
                    }
                }
                C34172GAp c34172GAp = (C34172GAp) this.A08.getValue();
                List list = c34172GAp.A04;
                list.clear();
                list.addAll(immutableListA0c);
                c34172GAp.A01 = z;
                return;
            }
            return;
        }
        if (iA09 < 2) {
            immutableListA0c = C18N.A0c();
        } else {
            immutableListA0c = ImmutableList.copyOf((Collection) arrayListA0t);
            C24750yX.A0F(immutableListA0c);
        }
        if (immutableListA0c.isEmpty()) {
        }
    }
}
