package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.service.model.IgnoreMessageRequestsParams;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GTc implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1761$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public GTc(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1761$t = i;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        ListenableFuture listenableFutureA09;
        C4LW ez5;
        Executor executorA0E;
        FNA fna;
        switch (this.f1761$t) {
            case 0:
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                C32828Fcv c32828Fcv = (C32828Fcv) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                Runnable runnable = (Runnable) this.A02;
                if (i >= 0) {
                    String[] strArr = c32828Fcv.A0G;
                    if (i < strArr.length) {
                        String str = strArr[i];
                        Resources resources = context.getResources();
                        EffectItem effectItem = ((C91K) AbstractC165617oR.A0m(c32828Fcv.A03, fbUserSession, 66492)).A00;
                        if (effectItem == null) {
                            return;
                        }
                        if (C24750yX.areEqual(str, AbstractC10760Rg.A0Z("[FB-only] effect_id: ", ((BaseItem) effectItem).A09))) {
                            String str2 = ((BaseItem) effectItem).A09;
                            if (str2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Object systemService = context.getSystemService("clipboard");
                            C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("effectId", str2));
                            AbstractC22355AkG.A1V(ECH.A0e(c32828Fcv.A0E), context.getResources().getString(2132032109));
                            return;
                        }
                        if (C24750yX.areEqual(str, "[FB-only] Report Bug")) {
                            String str3 = ((BaseItem) effectItem).A09;
                            if (str3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C52W c52w = (C52W) C273418w.A0D(c32828Fcv.A04);
                            N3P n3p = new N3P();
                            n3p.A00(context);
                            n3p.A01(FN1.A06);
                            n3p.A0H = AbstractC10760Rg.A0k("Effect id: ", str3, " \n");
                            c52w.A0C(new NE8(n3p));
                            return;
                        }
                        C24750yX.A0F(resources);
                        if (C24750yX.areEqual(str, AbstractC93744aC.A0k(resources, 2132021987))) {
                            C209659yG c209659yG = (C209659yG) C273418w.A0D(c32828Fcv.A05);
                            C273418w.A0G(c32828Fcv.A06);
                            C209659yG.A00(fbUserSession, new C209219x1(effectItem, C0RG.A0u, null, null), c209659yG, null, C0RG.A1O, c209659yG.A01());
                            GK2 gk2 = (GK2) C273418w.A0D(c32828Fcv.A09);
                            String strValueOf = String.valueOf(effectItem.A01());
                            HRJ hrjA0J = ECH.A0J(c32828Fcv.A08);
                            C24750yX.A0G(hrjA0J, 3);
                            AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC93754aD.A0m(gk2.A00, fbUserSession, 68177)).A01();
                            InterfaceC881448s interfaceC881448s = CameraModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s);
                            CameraModel cameraModel = (CameraModel) abstractC186988qxA01.A05(interfaceC881448s);
                            FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                            if (fragmentActivity != null) {
                                boolean z = cameraModel != null ? cameraModel.cameraOn : false;
                                GK2.A00(fbUserSession, gk2, z);
                                C0X0 c0x0BH4 = fragmentActivity.BH4();
                                if (c0x0BH4 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                C135276Vx c135276Vx = (C135276Vx) hrjA0J;
                                GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                                gd9A0b.A08 = EnumC113315Th.A0M;
                                gd9A0b.A00 = EnumC113335Tj.A0s;
                                gd9A0b.A0B = strValueOf;
                                C2N6.A07(strValueOf, "objectId");
                                gd9A0b.A04 = ThreadKey.A0E(0L);
                                gd9A0b.A0F = true;
                                FRXParams fRXParams = new FRXParams(gd9A0b);
                                FbUserSession fbUserSession2 = C19p.A07;
                                c135276Vx.A06.A03(c0x0BH4, C273418w.A04(c135276Vx.A04), fRXParams);
                                fragmentActivity.BH4().A0Z.add(new C34549GbM(fragmentActivity, hrjA0J, new C28143DNt(2, gk2, z), 0));
                                return;
                            }
                            return;
                        }
                        if (!C24750yX.areEqual(str, AbstractC93744aC.A0k(resources, 2132021986))) {
                            if (C24750yX.areEqual(str, AbstractC93744aC.A0k(resources, 2132021982))) {
                                ((C4C8) C273418w.A0D(c32828Fcv.A0A)).Chn(runnable);
                                return;
                            }
                            return;
                        }
                        ((C91K) AbstractC165617oR.A0m(c32828Fcv.A03, fbUserSession, 66492)).A00();
                        FYR fyr = (FYR) C273418w.A0D(c32828Fcv.A07);
                        C43993Koo c43993Koo = new C43993Koo(28, c32828Fcv, fbUserSession);
                        HKL hkl = HKL.A00;
                        boolean zA1a = AbstractC22357AkI.A1a(hkl);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        String str4 = ((BaseItem) effectItem).A09;
                        C24750yX.A0F(str4);
                        C24750yX.A0G(str4, 0);
                        graphQlQueryParamSetA0U.A06(AnonymousClass000.A00(68), str4);
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30683EaI.class, "EffectRemoveMutation", null, null, "fbandroid", 1585686603, 0, 1341945875L, 1341945875L, false, zA1a));
                        C273418w.A0G(fyr.A03);
                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                        AbstractC93734aB.A1N(c99824lLA02, 467814184544542L);
                        listenableFutureA09 = c1obA02.A06(c99824lLA02);
                        ez5 = new C30430EMt(0, fbUserSession, hkl, effectItem, c43993Koo, fyr);
                        C92X c92x = (C92X) C273418w.A0D(fyr.A01);
                        C92X.A00(c92x);
                        executorA0E = c92x.A01;
                        if (executorA0E == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                }
                throw AnonymousClass001.A0L("Invalid Menu Option Selected");
            case 1:
                C34411GQb.A00((FbUserSession) this.A02, (CallToActionContextParams) this.A01, (C34411GQb) this.A03, (CallToAction) this.A00);
                return;
            case 2:
                ThreadKey threadKey = (ThreadKey) this.A02;
                if (threadKey != null && (fna = (FNA) this.A00) != null) {
                    IgnoreMessagesDialogFragment ignoreMessagesDialogFragment = (IgnoreMessagesDialogFragment) this.A03;
                    C34447GSv c34447GSv = ignoreMessagesDialogFragment.A0B;
                    String str5 = ignoreMessagesDialogFragment.A05;
                    C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), "messenger_integrity_ignore_confirmed"), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                    if (C0JZ.A00(c56332fOA0I)) {
                        C34447GSv.A06(c56332fOA0I, threadKey, c34447GSv, fna);
                        c56332fOA0I.A0C(TraceFieldType.RequestID, str5);
                        if (ThreadKey.A0q(threadKey) || ThreadKey.A0k(threadKey)) {
                            ECH.A1E(c56332fOA0I, threadKey.A02);
                        }
                        c56332fOA0I.Beo();
                    }
                }
                IgnoreMessagesDialogFragment ignoreMessagesDialogFragment2 = (IgnoreMessagesDialogFragment) this.A03;
                HP1 hp1 = ignoreMessagesDialogFragment2.A01;
                if (hp1 != null) {
                    hp1.C8i();
                }
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                ThreadKey threadKey2 = ignoreMessagesDialogFragment2.A02;
                FNA fna2 = ignoreMessagesDialogFragment2.A03;
                if (threadKey2 != null) {
                    C34652Gd4 c34652Gd4 = (C34652Gd4) AbstractC165617oR.A0l(ignoreMessagesDialogFragment2, 100145);
                    String str6 = ignoreMessagesDialogFragment2.A05;
                    GCW gcw = new GCW(ignoreMessagesDialogFragment2, threadKey2, fna2);
                    C24750yX.A0G(fbUserSession3, 0);
                    if (!((C54182bI) C273418w.A0D(c34652Gd4.A01)).A00(threadKey2)) {
                        Bundle bundleA0G = C18N.A0G();
                        C273418w.A0G(c34652Gd4.A02);
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadKey2);
                        IgnoreMessageRequestsParams ignoreMessageRequestsParams = new IgnoreMessageRequestsParams();
                        ignoreMessageRequestsParams.A00 = immutableListM411of;
                        ignoreMessageRequestsParams.A01 = str6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bundleA0G.putParcelable(C18M.A00(1399), ignoreMessageRequestsParams);
                        listenableFutureA09 = ECG.A09(C1EO.A00(bundleA0G, fbUserSession3, CallerContext.A06(C34652Gd4.class), ECH.A0A(c34652Gd4.A00), C18M.A00(478), -268036448), true);
                        ez5 = new EZ5(gcw, 9);
                        executorA0E = C273418w.A0E(c34652Gd4.A04);
                        break;
                    } else {
                        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession3, 82295);
                        long jA0w = threadKey2.A0w();
                        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c34652Gd4.A03).A00("529121621636450");
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new GxF(mailboxFeatureA0Z, mailboxFutureImplA04, privacyContextA00, str6, 1, jA0w), false);
                        EDK.A03(mailboxFutureImplA04, gcw, c34652Gd4, 22);
                        return;
                    }
                } else {
                    AbstractC93744aC.A0O(ignoreMessagesDialogFragment2.A0A).flowEndFail(ignoreMessagesDialogFragment2.A00, "IgnoreMessagesDialogFragment::handleIgnoreConfirmed", "No threadKey provided");
                    return;
                }
                break;
            case 3:
                C40311pR c40311pR = ((C33810Fw6) this.A01).A00;
                C40311pR.A0A(c40311pR.A0d(), c40311pR, C1DM.A3A, false);
                C40311pR.A0F(c40311pR);
                ((C1080755n) ((FZV) this.A00).A02.get()).A05((FbUserSession) this.A02, ((User) this.A03).A17, 0);
                return;
            case 4:
                GPr.A00((Context) this.A00, (FbUserSession) this.A01, (InterfaceC36419HRz) this.A02, (GPr) this.A03);
                return;
            default:
                return;
        }
        C1E6.A0E(ez5, listenableFutureA09, executorA0E);
    }
}
