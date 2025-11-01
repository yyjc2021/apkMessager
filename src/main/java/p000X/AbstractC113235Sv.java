package p000X;

import android.os.Parcelable;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.UndefinedEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo.AiBotGetInfoEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.subscriptions.AiBotSubscriptionsEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.task.ContextualMessageInlineEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.threadsurfing.AiBotThreadSurfingEntity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC113235Sv {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0280  */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.5Si] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.6DJ] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0Fu] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractMap, java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InlineEntityMetadata A00(InterfaceC113135Si interfaceC113135Si, C6DJ c6dj, C130046Ad c130046Ad, String str, List list, boolean z) throws NoSuchMethodException, SecurityException {
        ?? A0E;
        Map mapA0E;
        Map mapA0E2;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        InterfaceC165277nf interfaceC165277nfA0H;
        C9DZ c9dzAAJ;
        C7G9 c7g9;
        ImmutableList immutableListA06;
        C139056fG c139056fGAgD2;
        C139066fH c139066fHA0E2;
        InterfaceC165277nf interfaceC165277nfA0H2;
        C9DZ c9dzAAJ2;
        ImmutableList immutableListA062;
        AbstractC187648sH abstractC187648sHA02;
        C7FQ c7fq;
        PhD phD;
        Parcelable aiBotThreadSurfingEntity;
        AbstractC187648sH abstractC187648sHA022;
        AbstractC187648sH abstractC187648sHA023;
        if (interfaceC113135Si == 0 || (abstractC187648sHA02 = ((AbstractC187648sH) interfaceC113135Si).A02(AnonymousClass638.class, "inline_entities")) == null) {
            A0E = 0;
        } else {
            ImmutableList immutableListA07 = new C7FX(abstractC187648sHA02.A00).A07("entities", C7FW.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = immutableListA07.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(new C153757Go(AbstractC93744aC.A11(it)));
            }
            A0E = C18N.A10();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                C153757Go c153757Go = (C153757Go) it2.next();
                JSONObject jSONObject = c153757Go.A00;
                C03R c03rA0y = C18O.A0y(AbstractC93744aC.A0X("offset", jSONObject), jSONObject.optInt("length"));
                Object obj = A0E.get(c03rA0y);
                Object obj2 = obj;
                if (obj == null) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    A0E.put(c03rA0y, arrayListA0t2);
                    obj2 = arrayListA0t2;
                }
                List list2 = (List) obj2;
                int iOrdinal = ((EnumC198329Yn) c153757Go.A08("type", EnumC198329Yn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
                PhH phH = null;
                arrayListA1R = null;
                ArrayList arrayListA1R = null;
                if (iOrdinal == 1) {
                    C153367Fb c153367FbA0D = c153757Go.A0D();
                    if (c153367FbA0D != null) {
                        AbstractC187648sH abstractC187648sHA024 = c153367FbA0D.A02(C7FZ.class, "ai_lookup_metadata");
                        c7fq = abstractC187648sHA024 != null ? new C7FQ(abstractC187648sHA024.A00) : null;
                    } else {
                        c7fq = null;
                    }
                    C153367Fb c153367FbA0D2 = c153757Go.A0D();
                    String strA0A = c153367FbA0D2 != null ? c153367FbA0D2.A0A("search_query") : null;
                    String strA0A2 = c153757Go.A0A("action_label");
                    if (strA0A2 == null) {
                        strA0A2 = "Get info";
                    }
                    String strA0A3 = c153757Go.A0A("context_token");
                    Integer numA0X = AbstractC93744aC.A0X("context_token_type", jSONObject);
                    if (c7fq != null) {
                        phD = (PhD) c7fq.A09("entity_type", PhD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        phH = (PhH) c7fq.A09("action_type", PhH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    } else {
                        phD = null;
                    }
                    AiBotGetInfoEntity aiBotGetInfoEntity = new AiBotGetInfoEntity();
                    aiBotGetInfoEntity.A05 = str;
                    aiBotGetInfoEntity.A06 = strA0A;
                    aiBotGetInfoEntity.A03 = strA0A2;
                    aiBotGetInfoEntity.A04 = strA0A3;
                    aiBotGetInfoEntity.A02 = numA0X;
                    aiBotGetInfoEntity.A01 = phD;
                    aiBotGetInfoEntity.A00 = phH;
                    aiBotThreadSurfingEntity = aiBotGetInfoEntity;
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        aiBotThreadSurfingEntity = UndefinedEntity.A00;
                    } else {
                        C153367Fb c153367FbA0D3 = c153757Go.A0D();
                        String strA0B = (c153367FbA0D3 == null || (abstractC187648sHA023 = c153367FbA0D3.A02(C153357Fa.class, "thread_surfing_metadata")) == null) ? null : new C153447Fj(abstractC187648sHA023.A00).A0B("matched_entity");
                        C153367Fb c153367FbA0D4 = c153757Go.A0D();
                        if (c153367FbA0D4 != null && (abstractC187648sHA022 = c153367FbA0D4.A02(C153357Fa.class, "thread_surfing_metadata")) != null) {
                            ImmutableList immutableListA05 = new C153447Fj(abstractC187648sHA022.A00).A05("prompts");
                            arrayListA1R = AnonymousClass177.A1R(immutableListA05);
                            Iterator it3 = immutableListA05.iterator();
                            while (it3.hasNext()) {
                                arrayListA1R.add(C18N.A17(it3.next(), null));
                            }
                        }
                        aiBotThreadSurfingEntity = new AiBotThreadSurfingEntity(strA0B, arrayListA1R);
                    }
                    list2.add(aiBotThreadSurfingEntity);
                } else {
                    C153367Fb c153367FbA0D5 = c153757Go.A0D();
                    String strA0A4 = c153367FbA0D5 != null ? c153367FbA0D5.A0A("reminder_topic") : null;
                    AiBotSubscriptionsEntity aiBotSubscriptionsEntity = new AiBotSubscriptionsEntity();
                    aiBotSubscriptionsEntity.A00 = strA0A4;
                    aiBotThreadSurfingEntity = aiBotSubscriptionsEntity;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list2.add(aiBotThreadSurfingEntity);
            }
        }
        C4A5 c4a5A03 = C1CO.A03();
        C1DO c1do = C1DO.A0A;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        if (!(mobileConfigUnsafeContext.AcD(c1do, 72341358232607582L) ? mobileConfigUnsafeContext.AcD(c1do, 72341358232673119L) : mobileConfigUnsafeContext.Ac4(72341358232673119L)) || c6dj == 0 || C18N.A04((ECS) c6dj) == 0) {
            mapA0E = null;
        } else {
            InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
            if (interfaceC114275YqBPU == null || (c139056fGAgD2 = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E2 = c139056fGAgD2.A0E()) == null || (interfaceC165277nfA0H2 = c139066fHA0E2.A0H()) == null || (c9dzAAJ2 = interfaceC165277nfA0H2.AAJ()) == null) {
                InterfaceC114275Yq interfaceC114275YqBPU2 = c6dj.BPU();
                if (interfaceC114275YqBPU2 == null || (c139056fGAgD = interfaceC114275YqBPU2.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (interfaceC165277nfA0H = c139066fHA0E.A0H()) == null || (c9dzAAJ = interfaceC165277nfA0H.AAJ()) == null || (c7g9 = (C7G9) c9dzAAJ.A02(C7G9.class, "streaming_action")) == null || AbstractC93754aD.A01(c7g9) != -151368484) {
                    mapA0E = null;
                } else {
                    ImmutableList immutableListA072 = new C7G0(c7g9.A00).A07("insertions", C153607Fz.class);
                    mapA0E = C18N.A10();
                    C4GG c4ggA0e = C18N.A0e(immutableListA072);
                    while (c4ggA0e.hasNext()) {
                        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) c4ggA0e.next();
                        if (abstractC187648sH != null) {
                            AbstractC187648sH abstractC187648sHA025 = new C7G7(abstractC187648sH.A00).A02(C7G6.class, "template_data");
                            Preconditions.checkNotNull(abstractC187648sHA025);
                            C24750yX.A0C(abstractC187648sHA025);
                            if (AbstractC93754aD.A01(abstractC187648sHA025) == 549834224 && (immutableListA06 = new C153627Gb(abstractC187648sHA025.A00).A06("thread_surfing_metadata", C153617Ga.class)) != null) {
                                Iterator it4 = immutableListA06.iterator();
                                int i = 0;
                                while (it4.hasNext()) {
                                    int i2 = i + 1;
                                    AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) it4.next();
                                    if (abstractC187648sH2 != null) {
                                        C153697Gi c153697Gi = new C153697Gi(abstractC187648sH2.A00);
                                        String strA0B2 = c153697Gi.A0B("matched_entity");
                                        ImmutableList immutableListA073 = c153697Gi.A07("thread_surfing_prompts", C153687Gh.class);
                                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                        Iterator it5 = immutableListA073.iterator();
                                        while (it5.hasNext()) {
                                            AbstractC187648sH abstractC187648sH3 = (AbstractC187648sH) it5.next();
                                            if (abstractC187648sH3 != null) {
                                                JSONObject jSONObject2 = abstractC187648sH3.A00;
                                                arrayListA0t3.add(C18N.A17(AbstractC93734aB.A19("prompt", jSONObject2), AbstractC93734aB.A19("prompt_id", jSONObject2)));
                                            }
                                        }
                                        Integer numValueOf = Integer.valueOf(i);
                                        mapA0E.put(new C03R(numValueOf, numValueOf), C24750yX.A07(new AiBotThreadSurfingEntity(strA0B2, arrayListA0t3)));
                                    }
                                    i = i2;
                                }
                            }
                        }
                    }
                }
            } else {
                ImmutableList immutableListA074 = c9dzAAJ2.A07("sections", C7G8.class);
                mapA0E = C18N.A10();
                C4GG c4ggA0e2 = C18N.A0e(immutableListA074);
                while (c4ggA0e2.hasNext()) {
                    C7G5 c7g5 = (C7G5) C1519278x.A00(c4ggA0e2);
                    if (c7g5 != null && AbstractC93754aD.A01(c7g5) == 549834224 && (immutableListA062 = new C153627Gb(c7g5.A00).A06("thread_surfing_metadata", C153617Ga.class)) != null) {
                        Iterator it6 = immutableListA062.iterator();
                        int i3 = 0;
                        while (it6.hasNext()) {
                            int i4 = i3 + 1;
                            AbstractC187648sH abstractC187648sH4 = (AbstractC187648sH) it6.next();
                            if (abstractC187648sH4 != null) {
                                C153697Gi c153697Gi2 = new C153697Gi(abstractC187648sH4.A00);
                                String strA0B3 = c153697Gi2.A0B("matched_entity");
                                ImmutableList immutableListA075 = c153697Gi2.A07("thread_surfing_prompts", C153687Gh.class);
                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                Iterator it7 = immutableListA075.iterator();
                                while (it7.hasNext()) {
                                    AbstractC187648sH abstractC187648sH5 = (AbstractC187648sH) it7.next();
                                    if (abstractC187648sH5 != null) {
                                        JSONObject jSONObject3 = abstractC187648sH5.A00;
                                        arrayListA0t4.add(C18N.A17(AbstractC93734aB.A19("prompt", jSONObject3), AbstractC93734aB.A19("prompt_id", jSONObject3)));
                                    }
                                }
                                Integer numValueOf2 = Integer.valueOf(i3);
                                mapA0E.put(new C03R(numValueOf2, numValueOf2), C24750yX.A07(new AiBotThreadSurfingEntity(strA0B3, arrayListA0t4)));
                            }
                            i3 = i4;
                        }
                    }
                }
                if (mapA0E.isEmpty()) {
                }
            }
        }
        if (list.isEmpty()) {
            list = C17700kr.A00;
        }
        if (c130046Ad == null || !C18N.A1X(C1CO.A03(), 72341736189337170L) || !C18N.A1X(C1CO.A03(), 72341736190320218L) || list.isEmpty()) {
            mapA0E2 = C05A.A0E();
        } else {
            mapA0E2 = C18N.A10();
            for (ContextualMessageEntity contextualMessageEntity : list) {
                mapA0E2.put(contextualMessageEntity.A02, C24750yX.A07(new ContextualMessageInlineEntity(contextualMessageEntity)));
            }
        }
        if (A0E == 0) {
            A0E = C05A.A0E();
        }
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        LinkedHashMap linkedHashMapA05 = C05A.A05(C05A.A05(A0E, mapA0E), mapA0E2);
        if (linkedHashMapA05.isEmpty()) {
            return null;
        }
        return new InlineEntityMetadata(linkedHashMapA05, z);
    }
}
