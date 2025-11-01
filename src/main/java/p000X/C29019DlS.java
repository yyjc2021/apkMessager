package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.meta.metaai.imagine.creation.impl.data.C0506xbc359ea7;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DlS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29019DlS extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1439$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29019DlS(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1439$t = i;
        this.A05 = str;
        this.A04 = obj;
        this.A03 = obj2;
        this.A06 = z;
        this.A02 = obj3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        Object obj2;
        Object obj3;
        boolean z;
        Object obj4;
        int i;
        if (this.f1439$t != 0) {
            obj3 = this.A03;
            obj2 = this.A04;
            obj4 = this.A02;
            z = this.A06;
            str = this.A05;
            i = 1;
        } else {
            str = this.A05;
            obj2 = this.A04;
            obj3 = this.A03;
            z = this.A06;
            obj4 = this.A02;
            i = 0;
        }
        C29019DlS c29019DlS = new C29019DlS(obj2, obj3, obj4, str, interfaceC09350Kg, i, z);
        c29019DlS.A01 = obj;
        return c29019DlS;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29019DlS) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0162 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objCollect;
        if (this.f1439$t != 0) {
            c0ay = C0AY.A02;
            if (this.A00 == 0) {
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                List list = (List) this.A03;
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A04;
                C4KY c4ky = (C4KY) this.A02;
                boolean z = this.A06;
                String str = this.A05;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C40957JZm c40957JZm = (C40957JZm) obj2;
                    arrayListA1R.add(AbstractC22356AkH.A11(new C0506xbc359ea7(imagineGenerationImageRepository, new C40957JZm(c40957JZm.A01, c40957JZm.A02, c40957JZm.A04, c40957JZm.A03, i, c40957JZm.A07, c40957JZm.A08, c40957JZm.A06, c40957JZm.A05), str, null, c4ky, i, z), c4d0));
                    i = i2;
                }
                this.A00 = 1;
                objCollect = AbstractC126935yV.A00(arrayListA1R, this);
                if (objCollect == c0ay) {
                    return c0ay;
                }
            }
            C0AX.A01(obj);
        } else {
            c0ay = C0AY.A02;
            if (this.A00 == 0) {
                C0AX.A01(obj);
                Object obj3 = this.A01;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                String str2 = this.A05;
                C24750yX.A0G(str2, 0);
                graphQlQueryParamSetA0U.A06("id", str2);
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = (AiBotImmersivePreviewFetchService) this.A04;
                AiBotImmersivePreviewFetchService.A07(aiBotImmersivePreviewFetchService);
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                graphQlQueryParamSetA0U.A04("is_voice_enabled", Boolean.valueOf(C34781ei.A0X(fbUserSession)));
                AiBotImmersivePreviewFetchService.A07(aiBotImmersivePreviewFetchService);
                graphQlQueryParamSetA0U.A05("preview_image_width", AbstractC22352AkD.A0k(C18N.A08(C1CO.A0B(fbUserSession, 0), 36607264689234067L)));
                AiBotImmersivePreviewFetchService.A07(aiBotImmersivePreviewFetchService);
                graphQlQueryParamSetA0U.A05("preview_image_height", AbstractC22352AkD.A0k(C18N.A08(C1CO.A08(), 36607264689299604L)));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BOA.class, null, "ImmersiveThreadAiBotInfo", null, "fbandroid", null, -5307283, 0, 1449924345L, 1449924345L, false, true));
                c84793wtA0F.A0B(this.A06 ? C18N.A0B(AiBotImmersivePreviewFetchService.A01(c84793wtA0F, aiBotImmersivePreviewFetchService), 72621686457566004L) : 0L);
                AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService.A03).A0D("graphql_query_start");
                Context context = (Context) this.A02;
                C0G7 c0g7A00 = C0G6.A00(new C22684Apk(c84793wtA0F, aiBotImmersivePreviewFetchService, AbstractC22354AkF.A08(context), fbUserSession, (InterfaceC09350Kg) null, 12, 42));
                C28961Dje c28961Dje = new C28961Dje(1, context, fbUserSession, aiBotImmersivePreviewFetchService, obj3);
                this.A00 = 1;
                objCollect = c0g7A00.collect(c28961Dje, this);
                if (objCollect == c0ay) {
                }
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
