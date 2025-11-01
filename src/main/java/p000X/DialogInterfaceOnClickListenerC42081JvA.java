package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.zero.zerobalance.p122ui.AutoflexDataAvailableScreen;
import com.google.common.base.Preconditions;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.JvA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42081JvA implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2287$t;
    public final Object A00;
    public final Object A01;

    public DialogInterfaceOnClickListenerC42081JvA(Object obj, Object obj2, int i) {
        this.f2287$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ImagineVideoGeneration imagineVideoGeneration;
        switch (this.f2287$t) {
            case 0:
                C41761Jn6 c41761Jn6 = (C41761Jn6) this.A00;
                Uri uri = (Uri) this.A01;
                C53996QlE.A0A.A05(new C43286KcG(uri, c41761Jn6, "open"));
                c41761Jn6.A02(uri);
                return;
            case 1:
                ((C41999JtV) this.A00).A07((FbUserSession) this.A01);
                return;
            case 2:
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                if (c41999JtV.A0S == null || c41999JtV.A0X == null) {
                    return;
                }
                c41999JtV.A07((FbUserSession) this.A01);
                C41999JtV.A02(c41999JtV);
                return;
            case 3:
                Intent intent = new Intent(AbstractC76793hO.A00(144));
                intent.setData(AbstractC93734aB.A0H(ECE.A00(65)));
                AbstractC10200Or.A09((Context) this.A00, intent);
                IZO.A00(((C40636JMe) this.A01).A00);
                return;
            case 4:
                SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Preconditions.checkNotNull(swipeableSavedRepliesTrayCreationView.A0D);
                SwipeableSavedRepliesTrayCreationView.A02(swipeableSavedRepliesTrayCreationView, AbstractC36437HSs.A0S(swipeableSavedRepliesTrayCreationView).getString(2132032583));
                ((C34422GQo) swipeableSavedRepliesTrayCreationView.A05.get()).A06(new KDN(fbUserSession, swipeableSavedRepliesTrayCreationView, 0), swipeableSavedRepliesTrayCreationView.A0D.longValue());
                break;
            case 5:
                ((PaymentFormEditTextView) this.A01).A0l(((String[]) this.A00)[i]);
                return;
            case 6:
                Context context = (Context) this.A01;
                Intent intentA0E = C18N.A0E(context, AutoflexDataAvailableScreen.class);
                dialogInterface.dismiss();
                ((C41704Jm7) this.A00).A00 = null;
                AbstractC10200Or.A09(context, intentA0E);
                return;
            case 7:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                Function0 function0 = (Function0) this.A00;
                C24750yX.A0G(function0, 0);
                C41786JnX c41786JnX = imagineVideoViewModel.A0D;
                Integer num = C0RG.A0j;
                ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                String str = imagineVideoParams.A08;
                ImagineVideoResponse.Success success = null;
                c41786JnX.A02(num, C0RG.A00, str, null, str, null, null, "ImagineVideoViewModel", JH9.A00(imagineVideoParams), imagineVideoParams.A0B, ImagineVideoViewModel.A02(imagineVideoViewModel, null), false, true);
                if (imagineVideoViewModel.A0R && (imagineVideoGeneration = imagineVideoViewModel.A01) != null) {
                    success = new ImagineVideoResponse.Success();
                    success.A00 = imagineVideoGeneration;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                ImagineVideoViewModel.A07(success, imagineVideoViewModel, new CancellationException("Finish without response"), function0);
                return;
            default:
                TaskViewModel taskViewModel = ((IMY) this.A01).A02;
                EnumC39894Iwd enumC39894Iwd = (EnumC39894Iwd) ((List) this.A00).get(i);
                C24750yX.A0G(enumC39894Iwd, 0);
                C22384Akk c22384Akk = taskViewModel.A02;
                C22384Akk.A02(C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A0E, CO1.A02, c22384Akk);
                C40945JZa c40945JZaA00 = TaskViewModel.A00(taskViewModel);
                C0WC c0wc = taskViewModel.A06;
                do {
                } while (!c0wc.AH4(c0wc.getValue(), HT5.A01(C40945JZa.A00(enumC39894Iwd, c40945JZaA00.A02, c40945JZaA00.A03, c40945JZaA00.A04, c40945JZaA00.A05, c40945JZaA00.A00), null, null, null, null, AbstractC36436HSr.A0l(c0wc), null, null, 507)));
        }
        dialogInterface.dismiss();
    }
}
