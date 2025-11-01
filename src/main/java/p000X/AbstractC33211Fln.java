package p000X;

import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Fln, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33211Fln {
    public static final AutomatedResponseCustomQuestionModel A00(String str, int i) {
        ImmutableList.m410of();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C2N6.A07(immutableListM410of, "buttons");
        C2N6.A07(str, "question");
        return new AutomatedResponseCustomQuestionModel(null, immutableListM410of, str, "", i, true);
    }
}
