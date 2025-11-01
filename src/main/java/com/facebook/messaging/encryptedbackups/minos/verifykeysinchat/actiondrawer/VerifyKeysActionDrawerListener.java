package com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.ImmutableMultimap;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC187088rA;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0X0;
import p000X.C1296068l;
import p000X.C131016Ek;
import p000X.C18N;
import p000X.C209489xe;
import p000X.C22561Ang;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29002Dks;
import p000X.C2BR;
import p000X.C2BT;
import p000X.C41681s6;
import p000X.C5L7;
import p000X.C5W0;
import p000X.C69P;
import p000X.C6BA;
import p000X.C6EC;
import p000X.C6EP;
import p000X.C6FN;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC21908AcS;
import p000X.InterfaceC22127AgD;
import p000X.InterfaceC90084Ig;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class VerifyKeysActionDrawerListener implements InterfaceC22127AgD {
    public FbUserSession A00;
    public InterfaceC90084Ig A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:19:0x0066, B:21:0x006b], limit reached: 79 */
    /* JADX WARN: Path cross not found for [B:29:0x008f, B:56:0x013b], limit reached: 79 */
    /* JADX WARN: Path cross not found for [B:57:0x013d, B:59:0x0151], limit reached: 79 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cd -> B:41:0x00e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0117 -> B:48:0x011c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C2BR c2br, VerifyKeysActionDrawerListener verifyKeysActionDrawerListener, InterfaceC21908AcS interfaceC21908AcS, InterfaceC09350Kg interfaceC09350Kg) {
        C29002Dks c29002Dks;
        AbstractCollection abstractCollectionA0t;
        boolean z;
        boolean z2;
        UserAction.User.Other other;
        UserAction.Action.TopLevelMessage topLevelMessage;
        ImmutableMultimap immutableMultimap;
        Collection collectionA1R;
        Iterator it;
        String str;
        if (C29002Dks.A00(0, interfaceC09350Kg)) {
            c29002Dks = (C29002Dks) interfaceC09350Kg;
            int i = c29002Dks.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29002Dks.A00 = i - Integer.MIN_VALUE;
            } else {
                c29002Dks = new C29002Dks(verifyKeysActionDrawerListener, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c29002Dks.A08;
        C0AY c0ay = C0AY.A02;
        int i2 = c29002Dks.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            abstractCollectionA0t = AnonymousClass001.A0t();
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C6EC c6ec = (C6EC) interfaceC164647mX.B09(C1296068l.A00);
            if ((c6ec != null ? c6ec.A02 : null) != null) {
                z = true;
                if (c6ec.A00 <= 0) {
                }
                boolean z3 = interfaceC164647mX.B09(C6FN.A00) != null;
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                z2 = abstractC187088rA.A0F;
                C5W0 c5w0 = abstractC187088rA.A05;
                if (z2) {
                    String str2 = c5w0.A0A;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = c5w0.A06;
                    C24750yX.A0C(str3);
                    other = new UserAction.User.Other(str3, str2);
                } else {
                    String str4 = c5w0.A06;
                    C24750yX.A0C(str4);
                    UserAction.User.Self self = new UserAction.User.Self();
                    self.A00 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    other = self;
                }
                if (!z2 && z) {
                    UserAction.Action.Edit edit = new UserAction.Action.Edit();
                    edit.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    topLevelMessage = edit;
                } else if (z2 || !z3) {
                    topLevelMessage = UserAction.Action.TopLevelMessage.A00;
                } else {
                    Long lA0l = AbstractC22352AkD.A0l(abstractC187088rA.A02);
                    UserAction.Action.Edit edit2 = new UserAction.Action.Edit();
                    edit2.A00 = lA0l;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    topLevelMessage = edit2;
                }
                abstractCollectionA0t.add(new UserAction(topLevelMessage, other));
                C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
                immutableMultimap = c6ep == null ? c6ep.A00 : null;
                if (immutableMultimap != null) {
                    return abstractCollectionA0t;
                }
                Collection collectionValues = immutableMultimap.values();
                collectionA1R = AnonymousClass177.A1R(collectionValues);
                it = collectionValues.iterator();
                if (!it.hasNext()) {
                }
            }
            z = false;
            if (interfaceC164647mX.B09(C6FN.A00) != null) {
            }
            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
            z2 = abstractC187088rA2.A0F;
            C5W0 c5w02 = abstractC187088rA2.A05;
            if (z2) {
            }
            if (!z2) {
            }
            if (z2) {
            }
            topLevelMessage = UserAction.Action.TopLevelMessage.A00;
            abstractCollectionA0t.add(new UserAction(topLevelMessage, other));
            C6EP c6ep2 = (C6EP) interfaceC164647mX.B09(C69P.A00);
            if (c6ep2 == null) {
            }
            if (immutableMultimap != null) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            collectionA1R = (Collection) c29002Dks.A07;
            Reactor reactor = (Reactor) c29002Dks.A06;
            it = (Iterator) c29002Dks.A05;
            Collection collection = (Collection) c29002Dks.A04;
            abstractCollectionA0t = (AbstractCollection) c29002Dks.A03;
            c2br = (C2BR) c29002Dks.A02;
            verifyKeysActionDrawerListener = (VerifyKeysActionDrawerListener) c29002Dks.A01;
            try {
                C0AX.A01(objA00);
            } catch (Exception unused) {
                str = null;
            }
            str = ((User) objA00).A0a.firstName;
            UserAction.Action.Reaction reaction = UserAction.Action.Reaction.A00;
            if (str == null) {
                str = reactor.A01;
            }
            UserAction userAction = new UserAction(reaction, new UserAction.User.Other(reactor.A00, str));
            collectionA1R.add(userAction);
            collectionA1R = collection;
            if (!it.hasNext()) {
                reactor = (Reactor) it.next();
                if (reactor.A03) {
                    UserAction.Action.Reaction reaction2 = UserAction.Action.Reaction.A00;
                    String str5 = reactor.A00;
                    C24750yX.A0G(str5, 1);
                    UserAction.User.Self self2 = new UserAction.User.Self();
                    self2.A00 = str5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    userAction = new UserAction(reaction2, self2);
                    collection = collectionA1R;
                    collectionA1R.add(userAction);
                    collectionA1R = collection;
                    if (!it.hasNext()) {
                        Iterator itA10 = AbstractC22353AkE.A10(collectionA1R);
                        while (itA10.hasNext()) {
                            abstractCollectionA0t.add(itA10.next());
                        }
                        return abstractCollectionA0t;
                    }
                } else {
                    UserKey userKeyA0a = C18N.A0a(reactor.A00);
                    try {
                    } catch (Exception unused2) {
                        collection = collectionA1R;
                        str = null;
                    }
                    FbUserSession fbUserSession = verifyKeysActionDrawerListener.A00;
                    Context contextA0D = C18N.A0D();
                    C24750yX.A0F(userKeyA0a);
                    C2BT c2btA00 = c2br.A00(contextA0D, fbUserSession, userKeyA0a);
                    c29002Dks.A01 = verifyKeysActionDrawerListener;
                    c29002Dks.A02 = c2br;
                    c29002Dks.A03 = abstractCollectionA0t;
                    c29002Dks.A04 = collectionA1R;
                    c29002Dks.A05 = it;
                    c29002Dks.A06 = reactor;
                    c29002Dks.A07 = collectionA1R;
                    c29002Dks.A00 = 1;
                    objA00 = C5L7.A00(c2btA00.A00(), c29002Dks);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    collection = collectionA1R;
                    str = ((User) objA00).A0a.firstName;
                    UserAction.Action.Reaction reaction3 = UserAction.Action.Reaction.A00;
                    if (str == null) {
                    }
                    UserAction userAction2 = new UserAction(reaction3, new UserAction.User.Other(reactor.A00, str));
                    collectionA1R.add(userAction2);
                    collectionA1R = collection;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        C0X0 c0x0BjJ = this.A01.BjJ();
        if (c0x0BjJ != null) {
            C273418w c273418wA0Q = AbstractC93754aD.A0Q(66826);
            AbstractC42681u7.A02(null, null, new C22561Ang(this, interfaceC21908AcS, c273418wA0Q, c0x0BjJ, (InterfaceC09350Kg) null, 34), AbstractC93754aD.A10(), 3);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
