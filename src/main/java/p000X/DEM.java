package p000X;

import android.content.Context;
import android.content.Intent;
import android.preference.Preference;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.activity.StorageSettingsEbUpsellActivity;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.scanner.NetworkVerificationQrCodeScannerActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity.Web2MobileResetActivity;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class DEM implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f1169$t;
    public final Object A00;
    public final Object A01;

    public DEM(Context context, C27382Cty c27382Cty, int i) {
        this.f1169$t = i;
        switch (i) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                this.A01 = c27382Cty;
                this.A00 = context;
                break;
            case 1:
            case 2:
            case 20:
            default:
                this.A00 = context;
                this.A01 = c27382Cty;
                break;
        }
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) throws Exception {
        Context context;
        Intent intentA0E;
        boolean z;
        C22C c22c;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I;
        MailboxFutureImpl mailboxFutureImplA06;
        int i;
        C27382Cty c27382Cty;
        C22I c22iA0D;
        Object obj;
        int i2;
        Context context2;
        String str;
        int i3;
        Context context3;
        String str2;
        Toast toastMakeText;
        switch (this.f1169$t) {
            case 0:
                C27382Cty c27382Cty2 = (C27382Cty) this.A01;
                C27992DHo.A00(AbstractC22358AkJ.A0M(c27382Cty2.A07).A0G("EncryptedBackupsDeveloperOptions", false, true, false), this.A00, c27382Cty2, 8);
                return true;
            case 1:
                context = (Context) this.A00;
                C24750yX.A0G(context, 0);
                intentA0E = C18N.A0E(context, Web2MobileResetActivity.class);
                intentA0E.addFlags(603979776);
                AbstractC22362AkN.A15(context, intentA0E, ((C27382Cty) this.A01).A0F);
                return true;
            case 2:
                context = (Context) this.A00;
                C24750yX.A0G(context, 0);
                intentA0E = C18N.A0E(context, StorageSettingsEbUpsellActivity.class);
                AbstractC22362AkN.A15(context, intentA0E, ((C27382Cty) this.A01).A0F);
                return true;
            case 3:
                C27382Cty c27382Cty3 = (C27382Cty) this.A01;
                z = false;
                C27382Cty.A00((Context) this.A00, "Triggering opening an epoch", 0);
                C22B c22b = AbstractC22358AkJ.A0M(c27382Cty3.A07).A00;
                if (c22b.A03.A00()) {
                    c22c = c22b.A04;
                    DTR dtr = DTR.A00;
                    interfaceExecutorC879147rA0I = C18O.A0I(c22c);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, dtr);
                    i = 10;
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C56232Ryg(c22c, mailboxFutureImplA06, i), z);
                    return true;
                }
                C18960nH.A0E("EncryptedBackupsManagerApi", "api disabled by GK");
                return true;
            case 4:
                C27382Cty c27382Cty4 = (C27382Cty) this.A01;
                z = false;
                C27382Cty.A00((Context) this.A00, "Triggering closing an epoch", 0);
                C22B c22b2 = AbstractC22358AkJ.A0M(c27382Cty4.A07).A00;
                if (c22b2.A03.A00()) {
                    c22c = c22b2.A04;
                    DTQ dtq = DTQ.A00;
                    interfaceExecutorC879147rA0I = C18O.A0I(c22c);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, dtq);
                    i = 9;
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C56232Ryg(c22c, mailboxFutureImplA06, i), z);
                    return true;
                }
                C18960nH.A0E("EncryptedBackupsManagerApi", "api disabled by GK");
                return true;
            case 5:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = AbstractC22358AkJ.A0M(c27382Cty.A07).A0D(CLS.A04);
                obj = this.A00;
                i2 = 9;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 6:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = ((THD) C273418w.A0D(c27382Cty.A09)).A03();
                obj = this.A00;
                i2 = 11;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 7:
                C27382Cty c27382Cty5 = (C27382Cty) this.A01;
                C27382Cty.A00((Context) this.A00, "Delete recovery code from Block store", 0);
                ((THD) C273418w.A0D(c27382Cty5.A09)).A01();
                return true;
            case 8:
                C27382Cty c27382Cty6 = (C27382Cty) this.A01;
                C27382Cty.A00((Context) this.A00, "Triggering backup deletion", 0);
                C22A.A00(AbstractC22358AkJ.A0M(c27382Cty6.A07));
                return true;
            case 9:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = ((THD) C273418w.A0D(c27382Cty.A09)).A03();
                obj = this.A00;
                i2 = 13;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 10:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = ((THD) C273418w.A0D(c27382Cty.A09)).A03();
                obj = this.A00;
                i2 = 14;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 11:
                C27382Cty c27382Cty7 = (C27382Cty) this.A01;
                C27382Cty.A00((Context) this.A00, "moved back by one week", 0);
                Cr0 cr0 = (Cr0) C273418w.A0D(c27382Cty7.A04);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(cr0.A01);
                C28061Ce c28061Ce = C1DM.A5b;
                long jA06 = C18O.A06(fbSharedPreferencesA0B, AbstractC93754aD.A0a(cr0.A02, c28061Ce));
                Cr0 cr02 = (Cr0) C273418w.A0D(c27382Cty7.A04);
                C48c c48cA0A = C273418w.A0A(cr02.A01);
                C0M4 c0m4 = cr02.A02.A00;
                c48cA0A.CkB(AbstractC462821t.A01((C462721s) c0m4.get(), c28061Ce), jA06 - 604800000);
                c48cA0A.Co4(AbstractC462821t.A01((C462721s) c0m4.get(), C1DM.A5c));
                c48cA0A.commitImmediately();
                return true;
            case 12:
                String[] strArrA1b = C18N.A1b(AbstractC16250gj.A1H("Remove override", "PIN first -> SoftNux", "PIN first -> NewHardNux", "GDrive first -> SoftNux", "GDrive first -> HardNux", "Message Expiration for opt out users first -> SoftNux"), 0);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                C27382Cty c27382Cty8 = (C27382Cty) this.A01;
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c27382Cty8.A0A)).A04((Context) this.A00);
                c23061AwOA04.A0P("Choose Touch Point");
                c23061AwOA04.A0O(new DDF(atomicInteger, 60), strArrA1b, atomicInteger.get());
                DDE.A00(c23061AwOA04, "Save", atomicInteger, c27382Cty8, 14);
                c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27896DCk.A00, "Cancel");
                AbstractC22355AkG.A17(c23061AwOA04);
                return true;
            case 13:
                C468224d.A00((C468224d) C273418w.A0D(((C27382Cty) this.A01).A03)).A0F();
                context2 = (Context) this.A00;
                str = "NUX flow marked completed";
                toastMakeText = Toast.makeText(context2, str, 0);
                toastMakeText.show();
                return true;
            case 14:
                C27382Cty c27382Cty9 = (C27382Cty) this.A01;
                C27382Cty.A00((Context) this.A00, "Triggering backup", 0);
                ((C5QX) C273418w.A0D(c27382Cty9.A0B)).A04();
                return true;
            case 15:
                C27382Cty c27382Cty10 = (C27382Cty) this.A01;
                C27382Cty.A00((Context) this.A00, "Triggering restore", 0);
                ((C5QX) C273418w.A0D(c27382Cty10.A0B)).A05();
                return true;
            case 16:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = C22A.A02(AbstractC22358AkJ.A0M(c27382Cty.A07));
                obj = this.A00;
                i2 = 15;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 17:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = AbstractC22358AkJ.A0M(c27382Cty.A07).A0B();
                obj = this.A00;
                i2 = 16;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 18:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = AbstractC22358AkJ.A0M(c27382Cty.A07).A0A();
                obj = this.A00;
                i2 = 17;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 19:
                C27382Cty c27382Cty11 = (C27382Cty) this.A01;
                C93784aG c93784aG = (C93784aG) C273418w.A0D(c27382Cty11.A0A);
                Context context4 = (Context) this.A00;
                C23061AwO c23061AwOA042 = c93784aG.A04(context4);
                c23061AwOA042.A0P("Enter one-time code");
                EditText editText = new EditText(context4);
                editText.setInputType(1);
                editText.setHint("123456 (6digit code)");
                c23061AwOA042.A0I(editText);
                c23061AwOA042.A0G(new DBX(1, context4, editText, c27382Cty11), "OK");
                c23061AwOA042.A0E(DialogInterfaceOnClickListenerC27897DCl.A00, "Cancel");
                c23061AwOA042.A03();
                return true;
            case 20:
                Context context5 = (Context) this.A00;
                View viewRequireViewById = LayoutInflater.from(context5).inflate(C01932._name_removed__res_0x7f1e019e, (ViewGroup) null, false).requireViewById(R.id._name_removed__res_0x7f0b0744);
                C24750yX.A0C(viewRequireViewById);
                TextView textView = (TextView) viewRequireViewById;
                textView.setHint("eg 987654321");
                C27382Cty c27382Cty12 = (C27382Cty) this.A01;
                C23061AwO c23061AwOA043 = ((C93784aG) C273418w.A0D(c27382Cty12.A0A)).A04(context5);
                c23061AwOA043.A0P("Enter Trusted Friend's FBID");
                c23061AwOA043.A0I(textView);
                c23061AwOA043.A0G(new DBX(2, context5, textView, c27382Cty12), "Send");
                c23061AwOA043.A03();
                return true;
            case 21:
                c27382Cty = (C27382Cty) this.A01;
                c22iA0D = AbstractC22358AkJ.A0M(c27382Cty.A07).A0C();
                obj = this.A00;
                i2 = 18;
                C27992DHo.A00(c22iA0D, obj, c27382Cty, i2);
                return true;
            case 22:
                Context context6 = (Context) this.A00;
                C24750yX.A0G(context6, 1);
                AbstractC22354AkF.A10(context6, C18N.A0E(context6, NetworkVerificationQrCodeScannerActivity.class), AbstractC22359AkK.A0q());
                return true;
            case 23:
                C27382Cty c27382Cty13 = (C27382Cty) this.A01;
                NP1 np1 = (NP1) C273418w.A0D(c27382Cty13.A0E);
                i3 = 0;
                C24750yX.A0G(c27382Cty13.A00, 0);
                np1.A0D(2);
                np1.A0A();
                np1.A09();
                NP1.A05(np1, C273418w.A00(np1.A01) - (AbstractC22357AkI.A0V(np1.A03).A02() * 86400000));
                context3 = (Context) this.A00;
                str2 = "Banner flags set";
                toastMakeText = Toast.makeText(context3, str2, i3);
                toastMakeText.show();
                return true;
            case 24:
                NP1 np12 = (NP1) C273418w.A0D(((C27382Cty) this.A01).A0E);
                np12.A0D(1);
                np12.A0A();
                np12.A09();
                np12.A09();
                NP1.A05(np12, C273418w.A00(np12.A01) - (AbstractC22357AkI.A0V(np12.A03).A04() * 86400000));
                AbstractC165607oQ.A1G((Context) this.A00, "Bottomsheet flags set", 0);
                return true;
            case 25:
                NP1 np13 = (NP1) C273418w.A0D(((C27382Cty) this.A01).A0E);
                np13.A0D(2);
                np13.A0A();
                NP1.A05(np13, C273418w.A00(np13.A01) - (AbstractC22357AkI.A0V(np13.A03).A03() * 86400000));
                context2 = (Context) this.A00;
                str = "Fullscreen flags set";
                toastMakeText = Toast.makeText(context2, str, 0);
                toastMakeText.show();
                return true;
            default:
                NP1 np14 = (NP1) C273418w.A0D(((C27382Cty) this.A01).A0E);
                FbUserSession fbUserSession = np14.A00;
                FbInjector.A00();
                C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
                try {
                    Object objA0n = AbstractC93754aD.A0n(C27664CzZ.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbPinReminderDeleteAllRemindersMutation.Builder");
                    C1E6.A0E(new C28516Dc6(3), c1obA0M.A06(DJ0.A00((DJ0) objA0n)), C4aJ.A00);
                    i3 = 0;
                    np14.A0D(0);
                    np14.A0A();
                    NP1.A05(np14, 0L);
                    np14.A05 = false;
                    context3 = (Context) this.A00;
                    str2 = "Banner flags reset";
                    toastMakeText = Toast.makeText(context3, str2, i3);
                    toastMakeText.show();
                    return true;
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e);
                    }
                    throw e;
                }
        }
    }
}
