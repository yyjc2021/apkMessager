package com.facebook.xapp.messaging.tee.data;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.C08O;
import p000X.C24750yX;
import p000X.C31781EtH;
import p000X.C36170HHj;
import p000X.C36259HLk;
import p000X.C47R;
import p000X.InterfaceC09800Mt;

@Serializable
/* loaded from: classes7.dex */
public interface AiClientAction {
    public static final Companion Companion = Companion.A00;

    public final class Companion {
        public static final /* synthetic */ Companion A00 = new Companion();

        public final C47R serializer() {
            C36259HLk c36259HLk = new C36259HLk("com.facebook.xapp.messaging.tee.data.AiClientAction", new C08O(AiClientAction.class), new InterfaceC09800Mt[]{new C08O(C31781EtH.class)}, new C47R[]{C36170HHj.A00});
            List listAsList = Arrays.asList(new Annotation[0]);
            C24750yX.A0C(listAsList);
            c36259HLk.A00 = listAsList;
            return c36259HLk;
        }
    }
}
