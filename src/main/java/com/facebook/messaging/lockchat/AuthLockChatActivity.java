package com.facebook.messaging.lockchat;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.concurrent.Executor;
import javax.crypto.NoSuchPaddingException;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44811L6q;
import p000X.AbstractC46994MZq;
import p000X.AbstractC62092re;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C34300GHe;
import p000X.C46883MUi;
import p000X.C48701NLn;
import p000X.C59032Th5;
import p000X.C78243kI;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.InterfaceC50418ORt;
import p000X.InterfaceExecutorC879147r;
import p000X.LK4;

/* loaded from: classes9.dex */
public final class AuthLockChatActivity extends FbFragmentActivity implements InterfaceC50418ORt {
    public FbUserSession A00;
    public C34300GHe A01;
    public Integer A02 = AbstractC22354AkF.A0r();
    public Long A03;
    public boolean A04;

    public static final void A1A(AuthLockChatActivity authLockChatActivity) {
        int i = Build.VERSION.SDK_INT;
        Intent intent = authLockChatActivity.getIntent();
        Intent intent2 = (Intent) (i >= 33 ? intent.getParcelableExtra("new_intent", Intent.class) : intent.getParcelableExtra("new_intent"));
        if (intent2 != null) {
            AbstractC22359AkK.A16(authLockChatActivity, intent2);
        }
    }

    public static final void A1B(AuthLockChatActivity authLockChatActivity, Integer num) {
        if (authLockChatActivity.A03 == null || num == null) {
            return;
        }
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(AbstractC22361AkM.A0B(authLockChatActivity), 66406);
        boolean z = authLockChatActivity.A04;
        Long l = authLockChatActivity.A03;
        int iIntValue = num.intValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(z ? new C59032Th5(iIntValue, 3, mailboxFeature, null, l, mailboxFutureImplA04) : new C59032Th5(iIntValue, 3, mailboxFeature, l, null, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        this.A01 = (C34300GHe) AbstractC272018e.A05(99853);
        int intExtra = getIntent().getIntExtra("locked_status", -1);
        Integer numValueOf = Integer.valueOf(intExtra);
        this.A02 = numValueOf;
        if (numValueOf != null && intExtra == -1) {
            numValueOf = null;
        }
        this.A02 = numValueOf;
        this.A04 = AbstractC44811L6q.A1Z(AbstractC22351AkC.A00(573), getIntent());
        long longExtra = getIntent().getLongExtra("thread_key", -1L);
        Long lValueOf = Long.valueOf(longExtra);
        this.A03 = lValueOf;
        this.A03 = (lValueOf == null || longExtra != -1) ? lValueOf : null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 211) {
            if (i2 == -1) {
                A1B(this, this.A02);
                A1A(this);
                setResult(-1);
            } else if (i2 != 0) {
                return;
            }
            finish();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws Throwable {
        int iA00 = C0DX.A00(1671390880);
        super.onPause();
        C34300GHe c34300GHe = this.A01;
        if (c34300GHe == null) {
            C24750yX.A0O("authenticator");
            throw C0RU.createAndThrow();
        }
        C48701NLn c48701NLn = c34300GHe.A00;
        if (c48701NLn != null) {
            c48701NLn.A01();
        }
        C0DX.A07(-692444302, iA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0129  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() throws NoSuchPaddingException, Resources.NotFoundException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i;
        String strA0t;
        String strA0t2;
        int i2;
        int iA00 = C0DX.A00(-662004830);
        super.onStart();
        if (this.A01 == null) {
            C24750yX.A0O("authenticator");
        } else if (C78243kI.A03(AbstractC22353AkE.A08(this)).A04(255) != 0) {
            if (this.A01 != null) {
                if (C78243kI.A03(AbstractC22353AkE.A08(this)).A04(255) != 12) {
                    AbstractC272018e.A05(68401);
                    MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
                    C24750yX.A0I(this, migColorSchemeA0Y);
                    C23061AwO c23061AwO = new C23061AwO(this, migColorSchemeA0Y);
                    c23061AwO.A05(2132024857);
                    DialogInterfaceOnClickListenerC48749NQv.A02(c23061AwO, this, 24, 2132024858);
                    c23061AwO.A0B(DialogInterfaceOnClickListenerC48749NQv.A01(this, 25), 2132024856);
                    AbstractC22355AkG.A17(c23061AwO);
                    i = -1856205777;
                }
                C0DX.A07(i, iA00);
                return;
            }
            C24750yX.A0O("authenticator");
        } else if (this.A01 != null) {
            boolean z = !AnonymousClass001.A1O(C78243kI.A03(AbstractC22353AkE.A08(this)).A04(255));
            boolean z2 = false;
            C34300GHe c34300GHe = this.A01;
            if (z) {
                if (c34300GHe != null) {
                    if (this.A00 != null) {
                        Integer num = this.A02;
                        if (num != null && num.intValue() == 1) {
                            z2 = true;
                        }
                        C34300GHe.A00(this, z2);
                        i = -1000415255;
                        C0DX.A07(i, iA00);
                        return;
                    }
                    C24750yX.A0O("fbUserSession");
                }
                C24750yX.A0O("authenticator");
            } else {
                if (c34300GHe != null) {
                    boolean zA1U = AbstractC93754aD.A1U(C78243kI.A03(AbstractC22353AkE.A08(this)).A04(255), 12);
                    C34300GHe c34300GHe2 = this.A01;
                    if (zA1U) {
                        if (c34300GHe2 != null) {
                            Integer num2 = this.A02;
                            if (num2 != null && num2.intValue() == 1) {
                                z2 = true;
                            }
                            LK4 lk4 = new LK4(this, c34300GHe2);
                            Executor mainExecutor = getMainExecutor();
                            C24750yX.A0C(mainExecutor);
                            c34300GHe2.A00 = new C48701NLn(lk4, this, mainExecutor);
                            if (z2) {
                                strA0t = C18N.A0t(this, 2132020011);
                                strA0t2 = C18N.A0t(this, 2132020008);
                                i2 = 2132020010;
                            } else {
                                strA0t = C18N.A0t(this, 2132020042);
                                strA0t2 = C18N.A0t(this, 2132020039);
                                i2 = 2132020041;
                            }
                            C46883MUi c46883MUiA00 = AbstractC46994MZq.A00(strA0t2, C18N.A0t(this, i2), null, strA0t, 0, false);
                            C48701NLn c48701NLn = c34300GHe2.A00;
                            if (c48701NLn != null) {
                                C48701NLn.A00(null, c46883MUiA00, c48701NLn);
                            }
                            i = 1316854803;
                            C0DX.A07(i, iA00);
                            return;
                        }
                    } else if (c34300GHe2 != null) {
                        if (this.A00 != null) {
                            Integer num3 = this.A02;
                            if (num3 != null && num3.intValue() == 1) {
                                z2 = true;
                            }
                            C34300GHe.A00(this, z2);
                            i = 1316854803;
                            C0DX.A07(i, iA00);
                            return;
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                }
                C24750yX.A0O("authenticator");
            }
        }
        throw C0RU.createAndThrow();
    }
}
