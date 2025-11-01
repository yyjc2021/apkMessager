package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.participation.secondarydata.ParticipationSecondaryDataImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadview.titlebarviewstatesecondarydata.TitleBarViewStateSecondaryDataImplementation;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8uU */
/* loaded from: classes5.dex */
public final class C188438uU implements Observer {

    /* renamed from: $t */
    public final int f562$t;
    public final Object A00;

    @NeverInline
    public C188438uU(Object obj, int i) {
        this.f562$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        Integer numValueOf;
        int i;
        Activity activity;
        Window window;
        switch (this.f562$t) {
            case 0:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadSummary threadSummary = threadSummaryDataModel.A00;
                if (threadSummary != null && threadSummary.BJ7() == C2MT.A05) {
                    AnonymousClass794 anonymousClass794 = (AnonymousClass794) this.A00;
                    AnonymousClass289 anonymousClass289 = C5OH.A0A;
                    anonymousClass794.A09(null);
                    break;
                }
                break;
            case 1:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel2, 0);
                ThreadSummary threadSummary2 = threadSummaryDataModel2.A00;
                if (threadSummary2 != null) {
                    C27780D3w c27780D3w = C27780D3w.A00;
                    C181018fS c181018fS = (C181018fS) this.A00;
                    c27780D3w.A00(c181018fS.A06.BH4(), new DL4(c181018fS, 0), threadSummary2, c181018fS.A02, C18O.A0g(threadSummary2.A0i), ((C208329um) C273418w.A0D(c181018fS.A04)).A00());
                    LiveData liveData = c181018fS.A00;
                    if (liveData != null) {
                        liveData.removeObserver(this);
                        break;
                    }
                }
                break;
            case 2:
                Community community = (Community) obj;
                C24750yX.A0G(community, 0);
                ParticipationSecondaryDataImplementation participationSecondaryDataImplementation = (ParticipationSecondaryDataImplementation) this.A00;
                if (participationSecondaryDataImplementation.A05.get()) {
                    C180548eO c180548eO = participationSecondaryDataImplementation.A04;
                    Integer numA04 = community.A04();
                    if (numA04 != null) {
                        switch (numA04.intValue()) {
                            case 1:
                                i = 2;
                                break;
                            case 2:
                                i = 3;
                                break;
                            default:
                                i = 1;
                                break;
                        }
                        numValueOf = Integer.valueOf(i);
                    } else {
                        numValueOf = null;
                    }
                    c180548eO.A03(numValueOf, "groupParticipationStatus");
                    break;
                }
                break;
            case 3:
                C24750yX.A0G(obj, 0);
                ((TitleBarViewStateSecondaryDataImplementation) this.A00).A04.A01(EnumC177648We.class, obj);
                break;
            case 4:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel3, 0);
                ThreadSummary threadSummary3 = threadSummaryDataModel3.A00;
                if (threadSummary3 != null) {
                    ((MediaViewFragment) this.A00).A1U(threadSummary3);
                    break;
                }
                break;
            case 5:
                MontageComposerFragment montageComposerFragment = (MontageComposerFragment) this.A00;
                ThreadSummary threadSummary4 = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary4 != null) {
                    montageComposerFragment.A03 = threadSummary4;
                    break;
                }
                break;
            default:
                C61622qr c61622qr = (C61622qr) obj;
                if (c61622qr != null) {
                    Context context = ((C145026pn) this.A00).A01;
                    if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                        Number number = (Number) c61622qr.A01;
                        if (number != null) {
                            C43411vV.A02(window, number.intValue());
                        }
                        Number number2 = (Number) c61622qr.A00;
                        if (number2 != null) {
                            AbstractC43401vU.A03(window, number2.intValue());
                            break;
                        }
                    }
                }
                break;
        }
    }
}
