package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37466HrH extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public FeedbackBadResultParams A02;
    public Function0 A03;
    public Function0 A04;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        FeedbackBadResultParams feedbackBadResultParams = this.A02;
        Function0 function0 = this.A04;
        Function0 function02 = this.A03;
        AbstractC22363AkO.A1U(application, anonymousClass473, feedbackBadResultParams, function0);
        C24750yX.A0G(function02, 5);
        C37446Hqn c37446Hqn = new C37446Hqn(application);
        c37446Hqn.A00 = application;
        c37446Hqn.A01 = anonymousClass473;
        c37446Hqn.A02 = feedbackBadResultParams;
        c37446Hqn.A09 = function0;
        c37446Hqn.A08 = function02;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(application, anonymousClass473);
        FeedbackRepository feedbackRepository = new FeedbackRepository();
        feedbackRepository.A00 = application;
        feedbackRepository.A01 = anonymousClass473;
        feedbackRepository.A02 = metaAIFeedbackNetworkService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37446Hqn.A04 = feedbackRepository;
        ImagineSource imagineSource = feedbackBadResultParams.A01;
        C39601Irr c39601Irr = new C39601Irr();
        c39601Irr.A00 = imagineSource;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37446Hqn.A06 = c39601Irr;
        ImagineGeneratedMedia imagineGeneratedMedia = feedbackBadResultParams.A02;
        c37446Hqn.A03 = imagineGeneratedMedia;
        c37446Hqn.A05 = JH7.A00(imagineGeneratedMedia, feedbackBadResultParams.A00);
        c37446Hqn.A07 = AbstractC40488JGh.A00();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37446Hqn;
    }
}
