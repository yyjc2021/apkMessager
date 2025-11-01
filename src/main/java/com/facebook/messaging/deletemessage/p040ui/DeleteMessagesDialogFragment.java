package com.facebook.messaging.deletemessage.p040ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.reliability.CancelReason;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C143016mQ;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30626EYl;
import p000X.C32878Fds;
import p000X.C35096GkW;
import p000X.DialogInterfaceC37358Hog;
import p000X.FKF;
import p000X.G4E;
import p000X.G5D;
import p000X.GDQ;
import p000X.LL8;

/* loaded from: classes7.dex */
public final class DeleteMessagesDialogFragment extends ConfirmActionDialogFragment {
    public FbUserSession A00;
    public C32878Fds A01;
    public Message A02;
    public ThreadKey A03;
    public G4E A04;
    public ImmutableSet A05;
    public ImmutableSet A06;
    public boolean A07;
    public final C273418w A08 = C273518x.A00(68559);

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setOnShowListener(null);
        return dialogA0y;
    }

    @Override // p000X.C09Z
    public void A0z() {
        String str;
        C32878Fds c32878Fds = this.A01;
        if (c32878Fds == null) {
            str = "messageDeleteHelper";
        } else {
            if (this.A00 != null) {
                LL8 ll8 = c32878Fds.A01;
                if (ll8 != null) {
                    ll8.A1S(null);
                }
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c32878Fds.A00;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                c32878Fds.A00 = null;
                super.A10();
                return;
            }
            str = "localFbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        G4E g4e = this.A04;
        if (g4e != null) {
            AbstractC93744aC.A0O(g4e.A04.A0I).flowEndCancel(g4e.A00, CancelReason.USER_CANCELLED);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00d8  */
    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        FbUserSession fbUserSession;
        int i2;
        int iA02 = C0DX.A02(2031897113);
        super.onCreate(bundle);
        this.A01 = (C32878Fds) AbstractC165617oR.A0l(this, 67178);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Parcelable parcelable = bundle2.getParcelable("message");
            if (parcelable != null) {
                Message message = (Message) parcelable;
                this.A02 = message;
                String str = "messageToDeleteFromArguments";
                if (message != null) {
                    String str2 = message.A1f;
                    String str3 = message.A1q;
                    this.A05 = str2 != null ? new SingletonImmutableSet(str2) : RegularImmutableSet.A05;
                    this.A06 = str3 != null ? new SingletonImmutableSet(str3) : RegularImmutableSet.A05;
                    Message message2 = this.A02;
                    if (message2 != null) {
                        ThreadKey threadKey = message2.A0V;
                        if (threadKey != null) {
                            this.A03 = threadKey;
                            this.A07 = bundle2.getBoolean("isChannel", false);
                            ImmutableSet immutableSet = this.A05;
                            if (immutableSet == null) {
                                str = "messageIdsToDelete";
                            } else {
                                immutableSet.size();
                                ConfirmActionParams confirmActionParams = (ConfirmActionParams) bundle2.getParcelable("params");
                                if (confirmActionParams != null) {
                                    super.A00 = confirmActionParams;
                                    fbUserSession = this.A00;
                                    if (fbUserSession == null) {
                                        if (C0A8.A01(this.mFragmentManager)) {
                                            C32878Fds c32878Fds = this.A01;
                                            if (c32878Fds == null) {
                                                str = "messageDeleteHelper";
                                            } else {
                                                Context contextRequireContext = requireContext();
                                                C0X0 parentFragmentManager = getParentFragmentManager();
                                                C35096GkW c35096GkW = new C35096GkW(fbUserSession, this);
                                                ThreadKey threadKey2 = this.A03;
                                                if (threadKey2 != null) {
                                                    boolean zA0p = ThreadKey.A0p(threadKey2);
                                                    LL8 ll8 = c32878Fds.A01;
                                                    if (ll8 == null || !ll8.A1T()) {
                                                        Resources resources = contextRequireContext.getResources();
                                                        LL8 ll8A01 = LL8.A01(parentFragmentManager, "deleteMessagesOperation");
                                                        c32878Fds.A01 = ll8A01;
                                                        ll8A01.A00 = new C30626EYl(resources, fbUserSession, c35096GkW, c32878Fds, 1);
                                                        GDQ gdq = (GDQ) AbstractC272018e.A07(contextRequireContext, 82473);
                                                        C24750yX.A0F(resources);
                                                        ll8A01.A1S(gdq.A03(contextRequireContext, AbstractC93744aC.A0k(resources, zA0p ? 2132033589 : 2132025861)));
                                                    }
                                                }
                                                str = "threadKey";
                                            }
                                        }
                                        C0DX.A08(-2082982004, iA02);
                                        return;
                                    }
                                    str = "localFbUserSession";
                                } else if (this.A02 != null) {
                                    String strA0x = AbstractC22354AkF.A0x(this, 2132021593);
                                    C273418w.A0G(this.A08);
                                    FbUserSession fbUserSession2 = this.A00;
                                    if (fbUserSession2 != null) {
                                        ThreadKey threadKey3 = this.A03;
                                        if (threadKey3 != null) {
                                            boolean zA00 = C143016mQ.A00(fbUserSession2, threadKey3);
                                            String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), zA00 ? 2132024826 : 2132021549);
                                            String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), zA00 ? 2132021548 : 2132031582);
                                            Resources resourcesA05 = AbstractC93744aC.A05(this);
                                            if (this.A07) {
                                                i2 = 2132021545;
                                            } else {
                                                i2 = 2132021543;
                                                if (zA00) {
                                                    i2 = 2132024825;
                                                }
                                            }
                                            String strA0k3 = AbstractC93744aC.A0k(resourcesA05, i2);
                                            G5D g5d = new G5D(strA0k, strA0k2);
                                            g5d.A02 = strA0x;
                                            g5d.A03 = strA0k3;
                                            g5d.A01 = FKF.DELETE;
                                            confirmActionParams = new ConfirmActionParams(g5d);
                                            super.A00 = confirmActionParams;
                                            fbUserSession = this.A00;
                                            if (fbUserSession == null) {
                                            }
                                        }
                                        str = "threadKey";
                                    }
                                    str = "localFbUserSession";
                                }
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = -1102435533;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1518490145;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1105349890;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
    }
}
