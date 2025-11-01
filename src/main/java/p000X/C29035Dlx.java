package p000X;

import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.GenAIViewModels;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.ImagineRawData;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.ImagineViewModel;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.LLMResponse;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MediaItem;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MemoryDisclosure;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MemoryUpdate;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MemoryUpdateViewModel;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.NewMemory;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.ReelsData;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.ReelsViewModel;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.SearchViewModel;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.SourceItem;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.TransparencyViewModel;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.VisualCanvas;
import com.facebook.rsys.metaaivoicestate.gen.GenAiBizAgentViewModel;
import com.facebook.rsys.metaaivoicestate.gen.GenAiTextPromptViewModel;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.PromptData;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonReader;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29035Dlx extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1455$t;
    public int A00;
    public Object A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29035Dlx(LifecycleOwner lifecycleOwner, C2ON c2on, C23154Ay6 c23154Ay6, String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1455$t = 2;
        this.A06 = c23154Ay6;
        this.A02 = j;
        this.A04 = lifecycleOwner;
        this.A05 = function1;
        this.A08 = z;
        this.A03 = c2on;
        this.A07 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        long j;
        Object obj4;
        Object obj5;
        boolean z;
        Object obj6;
        String str;
        int i;
        switch (this.f1455$t) {
            case 0:
                obj2 = this.A06;
                obj3 = this.A01;
                j = this.A02;
                obj4 = this.A04;
                obj5 = this.A05;
                z = this.A08;
                obj6 = this.A03;
                str = this.A07;
                i = 0;
                break;
            case 1:
                obj3 = this.A01;
                obj2 = this.A06;
                j = this.A02;
                obj4 = this.A04;
                obj5 = this.A05;
                z = this.A08;
                obj6 = this.A03;
                str = this.A07;
                i = 1;
                break;
            default:
                C23154Ay6 c23154Ay6 = (C23154Ay6) this.A06;
                long j2 = this.A02;
                C29035Dlx c29035Dlx = new C29035Dlx((LifecycleOwner) this.A04, (C2ON) this.A03, c23154Ay6, this.A07, interfaceC09350Kg, (Function1) this.A05, j2, this.A08);
                c29035Dlx.A01 = obj;
                return c29035Dlx;
        }
        return new C29035Dlx(obj3, obj2, obj4, obj5, obj6, str, interfaceC09350Kg, i, j, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29035Dlx) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x030f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0608 A[PHI: r25
      0x0608: PHI (r25v2 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan) = 
      (r25v1 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v4 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
      (r25v0 com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan)
     binds: [B:194:0x0377, B:191:0x0369, B:335:0x05ff, B:309:0x057f, B:311:0x058b, B:313:0x059f, B:315:0x05a7, B:318:0x05c0, B:186:0x035d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0631 A[PHI: r12
      0x0631: PHI (r12v8 java.lang.String) = (r12v3 java.lang.String), (r12v9 java.lang.String) binds: [B:344:0x062f, B:342:0x0623] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x072c A[PHI: r12
      0x072c: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v8 java.lang.String) binds: [B:344:0x062f, B:346:0x0633] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0551 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v74 */
    /* JADX WARN: Type inference failed for: r10v75, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v76, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v77, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v93 */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r24v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.facebook.rp.platform.metaai.rsys.voicestate.LLMResponse] */
    /* JADX WARN: Type inference failed for: r2v49, types: [X.KLS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v56, types: [X.Dcg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.facebook.rp.platform.metaai.rsys.voicestate.LLMResponse] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.facebook.rp.platform.metaai.rsys.voicestate.LLMResponse] */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v75 */
    /* JADX WARN: Type inference failed for: r9v76 */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.facebook.rp.platform.metaai.rsys.voicestate.StoredMemory[]] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? A0t;
        Object value;
        C28551Dcf c28551Dcf;
        GenAIViewModels genAIViewModels;
        MemoryUpdateViewModel memoryUpdateViewModel;
        MemoryUpdate memoryUpdate;
        NewMemory[] newMemoryArr;
        boolean z;
        ?? r9;
        C26217CYz c26217CYz;
        LLMResponse lLMResponse;
        CZ5 cz5;
        CharSequence string;
        boolean z2;
        VisualCanvas visualCanvas;
        Object value2;
        C22606AoP c22606AoP;
        String str;
        String str2;
        String str3;
        boolean z3;
        boolean z4;
        String str4;
        int i;
        VisualCanvas visualCanvas2;
        BWA bwa;
        List listA0j;
        MetaAiBotContent metaAiBotContent;
        GenAiBizAgentViewModel genAiBizAgentViewModel;
        ArrayList arrayList;
        MetaAiBotContent metaAiBotContent2;
        String str5;
        JsonReader jsonReader;
        JsonElement jsonElementA00;
        JsonArray asJsonArray;
        GenAIViewModels genAIViewModels2;
        TransparencyViewModel transparencyViewModel;
        String str6;
        Object value3;
        GenAIViewModels genAIViewModels3;
        ImagineViewModel imagineViewModel;
        ReelsViewModel reelsViewModel;
        SearchViewModel searchViewModel;
        String str7;
        SourceItem[] sourceItemArr;
        String[] strArr;
        SourceItem[] sourceItemArr2;
        ArrayList arrayList2;
        String string2;
        SourceItem[] sourceItemArr3;
        ReelsData[] reelsDataArr;
        String str8;
        ImagineRawData[] imagineRawDataArr;
        Object value4;
        MetaAiBotContent metaAiBotContent3;
        GenAiTextPromptViewModel genAiTextPromptViewModel;
        ArrayList arrayList3;
        MetaAiBotContent metaAiBotContent4;
        MetaAiBotContent metaAiBotContent5;
        MetaAiCaption metaAiCaption;
        MetaAiUserContent metaAiUserContent;
        MetaAiCaption metaAiCaption2;
        MetaAiUserContent metaAiUserContent2;
        MetaAiCaption metaAiCaption3;
        Object value5;
        switch (this.f1455$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C23154Ay6 c23154Ay6 = (C23154Ay6) this.A06;
                CZ8 cz8 = (CZ8) this.A01;
                long j = this.A02;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A04;
                Function1 function1 = (Function1) this.A05;
                boolean z5 = this.A08;
                C2ON c2on = (C2ON) this.A03;
                String str9 = this.A07;
                long j2 = C23154Ay6.A0k;
                C4CT c4ct = cz8.A00;
                MetaAiVoiceState metaAiVoiceState = cz8.A01;
                if (metaAiVoiceState != null && (metaAiUserContent2 = metaAiVoiceState.userContent) != null && (metaAiCaption3 = metaAiUserContent2.caption) != null && metaAiCaption3.text != null) {
                    C0WC c0wc = c23154Ay6.A0V;
                    do {
                        value5 = c0wc.getValue();
                    } while (!c0wc.AH4(value5, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value5, null, null, null, null, null, null, null, null, null, null, 0, -262209, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
                }
                CQB cqbA00 = D1J.A00(c4ct, metaAiVoiceState);
                PsiToolQueryPlan psiToolQueryPlan = null;
                FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = TUi.A00(c23154Ay6.A06);
                if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                    fOAMessagingAiVoiceLoggerA00.markerPointVoiceSessionStatus(cz8);
                }
                boolean z6 = c23154Ay6.A0f;
                String str10 = (!z6 || metaAiVoiceState == null || (metaAiUserContent = metaAiVoiceState.userContent) == null || (metaAiCaption2 = metaAiUserContent.caption) == null) ? null : metaAiCaption2.text;
                String str11 = (!z6 || metaAiVoiceState == null || (metaAiBotContent5 = metaAiVoiceState.botContent) == null || (metaAiCaption = metaAiBotContent5.caption) == null) ? null : metaAiCaption.text;
                MetaAiVoiceState metaAiVoiceState2 = cz8.A01;
                String str12 = (metaAiVoiceState2 == null || (metaAiBotContent4 = metaAiVoiceState2.botContent) == null) ? null : metaAiBotContent4.llmResponseContents;
                ?? r92 = 0;
                Throwable th = null;
                if (str12 != null) {
                    try {
                        th = (LLMResponse) new Gson().A06(str12, LLMResponse.class);
                        r92 = th;
                    } catch (Exception e) {
                        C78333kU.A00.A04("LLMResponse", AbstractC10760Rg.A1C("Failed to parse LLMResponse: ", e), th);
                        r92 = th;
                    }
                }
                if (metaAiVoiceState == null || (metaAiBotContent3 = metaAiVoiceState.botContent) == null || (genAiTextPromptViewModel = metaAiBotContent3.textPrompts) == null || (arrayList3 = genAiTextPromptViewModel.prompts) == null) {
                    A0t = C17700kr.A00;
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        String str13 = ((PromptData) it.next()).text;
                        if (str13 != null) {
                            arrayListA0t.add(str13);
                        }
                    }
                    A0t = AnonymousClass001.A0t();
                    for (Object obj2 : arrayListA0t) {
                        if (!AbstractC18130li.A0Q((String) obj2)) {
                            A0t.add(obj2);
                        }
                    }
                }
                if (str10 != null) {
                    c23154Ay6.A0N.invoke();
                } else if (str11 != null && C24750yX.areEqual(cqbA00, C25869CHp.A00)) {
                    C0WC c0wc2 = c23154Ay6.A0V;
                    do {
                        value = c0wc2.getValue();
                    } while (!c0wc2.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, 0, -65, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
                    c23154Ay6.A0M.invoke();
                }
                C25869CHp c25869CHp = C25869CHp.A00;
                if (C24750yX.areEqual(cqbA00, c25869CHp) && (str10 != null || str11 != null || r92 != 0)) {
                    c23154Ay6.A0J.invoke();
                    C0WC c0wc3 = c23154Ay6.A0V;
                    do {
                        value4 = c0wc3.getValue();
                    } while (!c0wc3.AH4(value4, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value4, null, null, null, null, null, null, null, null, null, null, 0, -2049, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, true, false, false, false, false, false, false)));
                }
                C0WC c0wc4 = c23154Ay6.A0V;
                String str14 = ((C22606AoP) c0wc4.getValue()).A0J;
                if (!C24750yX.areEqual(cqbA00, c25869CHp) || str11 == null) {
                    if (str10 == null) {
                    }
                    String str15 = ((C22606AoP) c0wc4.getValue()).A0G;
                    if (str10 != null || c23154Ay6.A0h) {
                        if (str11 == null) {
                        }
                        if (str10 != null) {
                            r92 = 0;
                        } else if (r92 == 0) {
                            r92 = c23154Ay6.A05;
                        }
                        c23154Ay6.A05 = r92;
                        c28551Dcf = null;
                        c28551Dcf = null;
                        c28551Dcf = null;
                        c28551Dcf = null;
                        arrayList2 = null;
                        c28551Dcf = null;
                        c28551Dcf = null;
                        if (r92 != 0 && (genAIViewModels3 = r92.genAIViewModels) != null) {
                            imagineViewModel = genAIViewModels3.imagineViewModel;
                            if (imagineViewModel != null || (imagineRawDataArr = imagineViewModel.imagineRawData) == null) {
                                reelsViewModel = genAIViewModels3.reelsViewModel;
                                if (reelsViewModel != null || (reelsDataArr = reelsViewModel.reelsData) == null) {
                                    searchViewModel = genAIViewModels3.searchViewModel;
                                    if (searchViewModel != null && ((str7 = searchViewModel.sourceUrl) != null || ((sourceItemArr3 = searchViewModel.sources) != null && sourceItemArr3.length != 0))) {
                                        boolean zA1S = AnonymousClass001.A1S(str7);
                                        C29067Dmc c29067Dmc = new C29067Dmc(c23154Ay6, 11);
                                        ?? A0D = 0;
                                        A0D = 0;
                                        sourceItemArr = searchViewModel.sources;
                                        if (sourceItemArr != null || sourceItemArr.length == 0) {
                                            strArr = searchViewModel.faviconUri;
                                            if (strArr != null) {
                                                A0D = AbstractC061004r.A0D(strArr);
                                            }
                                        } else {
                                            MediaItem[] mediaItemArr = searchViewModel.facepileFavicons;
                                            if (mediaItemArr != null) {
                                                A0D = AnonymousClass001.A0t();
                                                for (MediaItem mediaItem : mediaItemArr) {
                                                    String strA00 = AbstractC26616Cgg.A00(null, mediaItem.url, mediaItem.urlFallback);
                                                    if (strA00 != null) {
                                                        try {
                                                            Uri uriA04 = C0C4.A04(strA00);
                                                            if (uriA04 != null && (string2 = uriA04.toString()) != null && string2.length() > 0) {
                                                                A0D.add(string2);
                                                            }
                                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        sourceItemArr2 = searchViewModel.sources;
                                        if (sourceItemArr2 != null) {
                                            ArrayList arrayListA0u = AnonymousClass001.A0u(sourceItemArr2.length);
                                            for (SourceItem sourceItem : sourceItemArr2) {
                                                String str16 = sourceItem.title;
                                                String str17 = sourceItem.subtitle;
                                                Uri uriA042 = C0C4.A04(sourceItem.url);
                                                String str18 = sourceItem.faviconUrl;
                                                arrayListA0u.add(new JZI(uriA042, str18 == null ? null : new C41767JnC(str18, null, null, 0.0f, 0.0f, 0L), str16, str17));
                                            }
                                            arrayList2 = arrayListA0u;
                                        }
                                        C28551Dcf c28551Dcf2 = new C28551Dcf();
                                        c28551Dcf2.A00 = str7;
                                        c28551Dcf2.A04 = zA1S;
                                        c28551Dcf2.A03 = c29067Dmc;
                                        c28551Dcf2.A01 = A0D;
                                        c28551Dcf2.A02 = arrayList2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c28551Dcf = c28551Dcf2;
                                    }
                                } else {
                                    List listA0D = AbstractC061004r.A0D(reelsDataArr);
                                    if (!listA0D.isEmpty()) {
                                        ArrayList<ReelsData> arrayListA0t2 = AnonymousClass001.A0t();
                                        for (Object obj3 : listA0D) {
                                            ReelsData reelsData = (ReelsData) obj3;
                                            String str19 = reelsData.thumbnailUrl;
                                            if (str19 != null && AbstractC22353AkE.A1Z(str19) && (str8 = reelsData.reelsUrl) != null && AbstractC22353AkE.A1Z(str8)) {
                                                arrayListA0t2.add(obj3);
                                            }
                                        }
                                        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
                                        for (ReelsData reelsData2 : arrayListA0t2) {
                                            String str20 = reelsData2.reelsUrl;
                                            if (str20 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            String str21 = reelsData2.thumbnailUrl;
                                            if (str21 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            String str22 = reelsData2.author;
                                            String str23 = reelsData2.profilePictureUrl;
                                            C28550Dce c28550Dce = new C28550Dce();
                                            c28550Dce.A02 = str20;
                                            c28550Dce.A03 = str21;
                                            c28550Dce.A00 = str22;
                                            c28550Dce.A01 = str23;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA1R.add(c28550Dce);
                                        }
                                        C43345Kdp c43345Kdp = new C43345Kdp(c23154Ay6, 4);
                                        ?? kls = new KLS();
                                        kls.A00 = arrayListA1R;
                                        kls.A01 = c43345Kdp;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c28551Dcf = kls;
                                    }
                                }
                            } else {
                                ImagineRawData imagineRawData = imagineRawDataArr.length == 0 ? null : imagineRawDataArr[0];
                                if (imagineRawData != null) {
                                    String str24 = imagineRawData.uri;
                                    String str25 = imagineRawData.mediaType;
                                    String str26 = imagineRawData.prompt;
                                    String str27 = imagineRawData.temporaryHandle;
                                    String str28 = imagineRawData.requestId;
                                    String str29 = imagineRawData.responseId;
                                    ?? c28552Dcg = new C28552Dcg();
                                    c28552Dcg.A00 = str24;
                                    c28552Dcg.A01 = str25;
                                    c28552Dcg.A02 = str26;
                                    c28552Dcg.A05 = str27;
                                    c28552Dcg.A03 = str28;
                                    c28552Dcg.A04 = str29;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c28551Dcf = c28552Dcg;
                                }
                            }
                        }
                        if (c28551Dcf != null) {
                            c23154Ay6.A0J.invoke();
                            C0WC c0wc5 = c23154Ay6.A0V;
                            do {
                                value3 = c0wc5.getValue();
                            } while (!c0wc5.AH4(value3, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value3, null, null, null, null, null, null, null, null, null, null, 0, -2049, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, true, false, false, false, false, false, false)));
                        }
                        Integer num = ((c28551Dcf instanceof C28552Dcg) || (c28551Dcf instanceof KLS)) ? C0RG.A00 : C0RG.A01;
                        LLMResponse lLMResponse2 = c23154Ay6.A05;
                        if ((str10 == null && str10.length() != 0) || lLMResponse2 == null || (genAIViewModels = lLMResponse2.genAIViewModels) == null || (memoryUpdateViewModel = genAIViewModels.memoryUpdateViewModel) == null || (memoryUpdate = memoryUpdateViewModel.memoryUpdate) == null) {
                            c26217CYz = null;
                        } else {
                            newMemoryArr = memoryUpdate.addedMemories;
                            z = true;
                            if ((newMemoryArr == null || newMemoryArr.length == 0) && ((r9 = memoryUpdate.removedMemories) == 0 || ((NewMemory[]) r9).length == 0)) {
                                z = false;
                            }
                            MemoryDisclosure memoryDisclosure = memoryUpdateViewModel.memoryDisclosure;
                            String str30 = memoryDisclosure != null ? memoryDisclosure.disclosureText : null;
                            c26217CYz = new C26217CYz();
                            c26217CYz.A01 = z;
                            c26217CYz.A00 = str30;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        CZ4 cz4A01 = C23154Ay6.A01(lLMResponse2, "ai_studio_memory_update");
                        CZ4 cz4A012 = C23154Ay6.A01(c23154Ay6.A05, "ai_studio_memory_disclosure");
                        lLMResponse = c23154Ay6.A05;
                        cz5 = null;
                        if (lLMResponse != null && (genAIViewModels2 = lLMResponse.genAIViewModels) != null && (transparencyViewModel = genAIViewModels2.transparencyViewModel) != null && (str6 = transparencyViewModel.adminText) != null && transparencyViewModel.ctaText != null && transparencyViewModel.ctaUrl != null) {
                            String strValueOf = String.valueOf(str6);
                            String strValueOf2 = String.valueOf(transparencyViewModel.ctaText);
                            String strValueOf3 = String.valueOf(transparencyViewModel.ctaUrl);
                            AbstractC93764aE.A0j(1, strValueOf, strValueOf2, strValueOf3);
                            cz5 = new CZ5();
                            cz5.A00 = strValueOf;
                            cz5.A01 = strValueOf2;
                            cz5.A02 = strValueOf3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        if (str11 != null || str10 != null) {
                            c23154Ay6.A0E.A02 = true;
                        }
                        string = ((C22606AoP) c0wc4.getValue()).A0E;
                        boolean z7 = ((C22606AoP) c0wc4.getValue()).A0Z;
                        z2 = cz8.A03;
                        if ((str10 != null || str10.length() == 0) && c23154Ay6.A0g && !z7 && (C24750yX.areEqual(cqbA00, C25866CHm.A00) || C24750yX.areEqual(cqbA00, C25868CHo.A00))) {
                            string = c23154Ay6.A00.getString(z2 ? 2132026804 : 2132026806);
                        } else if (!(str10 == null || str10.length() == 0 || (!C24750yX.areEqual(cqbA00, C25866CHm.A00) && !C24750yX.areEqual(cqbA00, C25868CHo.A00))) || C24750yX.areEqual(cqbA00, c25869CHp) || C24750yX.areEqual(cqbA00, C25870CHq.A00)) {
                            string = null;
                        } else if (c4ct instanceof BWA) {
                            InterfaceC880948m interfaceC880948m = c23154Ay6.A0R;
                            if (interfaceC880948m != null) {
                                interfaceC880948m.ADv(null);
                            }
                            c23154Ay6.A0R = null;
                            string = C23154Ay6.A00(lifecycleOwner, c23154Ay6, function1, j, z5);
                        }
                        if (C24750yX.areEqual(cqbA00, c25869CHp)) {
                            if (metaAiVoiceState != null) {
                                PsiToolRequest psiToolRequest = metaAiVoiceState.psiToolRequest;
                                if (psiToolRequest != null) {
                                    psiToolQueryPlan = psiToolRequest.psiToolQueryPlan;
                                }
                                str5 = metaAiVoiceState.envelopedOutput;
                                if (str5 == null) {
                                    try {
                                        try {
                                            try {
                                                jsonReader = new JsonReader(new StringReader(str5));
                                                boolean z8 = jsonReader.A08;
                                                jsonReader.A08 = true;
                                                try {
                                                    try {
                                                        jsonElementA00 = QAJ.A00(jsonReader);
                                                        jsonReader.A08 = z8;
                                                    } catch (OutOfMemoryError e2) {
                                                        StringBuilder sbA0n = AnonymousClass001.A0n("Failed parsing JSON source: ");
                                                        sbA0n.append(jsonReader);
                                                        throw new C55181Rc1(AnonymousClass001.A0e(" to Json", sbA0n), e2);
                                                    } catch (StackOverflowError e3) {
                                                        StringBuilder sbA0n2 = AnonymousClass001.A0n("Failed parsing JSON source: ");
                                                        sbA0n2.append(jsonReader);
                                                        throw new C55181Rc1(AnonymousClass001.A0e(" to Json", sbA0n2), e3);
                                                    }
                                                } catch (Throwable th2) {
                                                    jsonReader.A08 = z8;
                                                    throw th2;
                                                }
                                            } catch (IOException e4) {
                                                throw new C51981PQq(e4);
                                            } catch (NumberFormatException e5) {
                                                throw new C79503mi(e5);
                                            }
                                        } catch (C52131Pcf e6) {
                                            throw new C79503mi(e6);
                                        }
                                    } catch (Exception e7) {
                                        C78333kU.A00.A06("VisualCanvas", "Failed to parse VisualCanvas", e7);
                                    }
                                    if (!(jsonElementA00 instanceof C179858ct) && jsonReader.A0K() != C0RG.A1O) {
                                        throw new C79503mi("Did not consume the entire document.");
                                    }
                                    if ((jsonElementA00 instanceof JsonArray) && !jsonElementA00.getAsJsonArray().elements.isEmpty() && (asJsonArray = jsonElementA00.getAsJsonArray().get(0).getAsJsonObject().getAsJsonArray("visual_canvas")) != null && !asJsonArray.elements.isEmpty()) {
                                        visualCanvas = (VisualCanvas) new Gson().A05(asJsonArray.get(0).getAsJsonObject(), VisualCanvas.class);
                                        if (visualCanvas == null) {
                                        }
                                        do {
                                            value2 = c0wc4.getValue();
                                            c22606AoP = (C22606AoP) value2;
                                            if (metaAiVoiceState == null || (metaAiBotContent2 = metaAiVoiceState.botContent) == null || (str = metaAiBotContent2.botSpeakerId) == null) {
                                                str = ((C22606AoP) c23154Ay6.A0X.getValue()).A0H;
                                                if (metaAiVoiceState == null) {
                                                    MetaAiBotContent metaAiBotContent6 = metaAiVoiceState.botContent;
                                                    str2 = metaAiBotContent6 != null ? metaAiBotContent6.botSpeakerId : null;
                                                    str3 = str10;
                                                    if (((C22606AoP) c23154Ay6.A0X.getValue()).A0a) {
                                                        str3 = null;
                                                    }
                                                    z3 = !z2;
                                                    z4 = !cz8.A02;
                                                    str4 = (String) AbstractC12100Xa.A0V(A0t);
                                                    i = c23154Ay6.A07.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0);
                                                    if (visualCanvas != null) {
                                                        visualCanvas2 = C18O.A1Y(visualCanvas.resetAll, true) ? null : visualCanvas;
                                                    }
                                                }
                                            }
                                        } while (!c0wc4.AH4(value2, C22606AoP.A00(visualCanvas2, psiToolQueryPlan, null, cz4A012, cz4A01, cz5, cqbA00, c26217CYz, c28551Dcf, c22606AoP, null, null, null, string, num, str, str2, str11, str3, str4, i, -1947042240, 45, false, z3, z4, false, false, false, false, false, false, false)));
                                        if (c4ct instanceof BWA) {
                                            C23154Ay6.A03(c23154Ay6);
                                            C41803Jns c41803Jns = c23154Ay6.A0B;
                                            BRT brt = c23154Ay6.A03;
                                            C41803Jns.A00(c2on, EnumC77263iL.A01, null, c41803Jns, "conversation_auto_paused", brt != null ? brt.A0D : null, 1, 36, Integer.MIN_VALUE);
                                        }
                                        bwa = new BWA();
                                        bwa.A02 = false;
                                        bwa.A03 = true;
                                        bwa.A04 = false;
                                        bwa.A00 = null;
                                        bwa.A01 = null;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        if (C24750yX.areEqual(c4ct, bwa)) {
                                            c23154Ay6.A0I.invoke();
                                        }
                                        listA0j = (metaAiVoiceState == null || (metaAiBotContent = metaAiVoiceState.botContent) == null || (genAiBizAgentViewModel = metaAiBotContent.bizAgentViewModel) == null || (arrayList = genAiBizAgentViewModel.relatedProductIds) == null) ? null : AbstractC12100Xa.A0j(arrayList);
                                        if (str9 != null && str9.length() != 0 && listA0j != null && !listA0j.isEmpty()) {
                                            AbstractC42681u7.A02(null, null, C29053DmF.A01(c23154Ay6, listA0j, str9, null, 46), ViewModelKt.getViewModelScope(c23154Ay6), 3);
                                            break;
                                        }
                                    }
                                }
                            }
                            visualCanvas = ((C22606AoP) c23154Ay6.A0X.getValue()).A02;
                            do {
                                value2 = c0wc4.getValue();
                                c22606AoP = (C22606AoP) value2;
                                if (metaAiVoiceState == null) {
                                    str = ((C22606AoP) c23154Ay6.A0X.getValue()).A0H;
                                    if (metaAiVoiceState == null) {
                                    }
                                }
                            } while (!c0wc4.AH4(value2, C22606AoP.A00(visualCanvas2, psiToolQueryPlan, null, cz4A012, cz4A01, cz5, cqbA00, c26217CYz, c28551Dcf, c22606AoP, null, null, null, string, num, str, str2, str11, str3, str4, i, -1947042240, 45, false, z3, z4, false, false, false, false, false, false, false)));
                            if (c4ct instanceof BWA) {
                            }
                            bwa = new BWA();
                            bwa.A02 = false;
                            bwa.A03 = true;
                            bwa.A04 = false;
                            bwa.A00 = null;
                            bwa.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (C24750yX.areEqual(c4ct, bwa)) {
                            }
                            if (metaAiVoiceState == null) {
                                if (str9 != null) {
                                    AbstractC42681u7.A02(null, null, C29053DmF.A01(c23154Ay6, listA0j, str9, null, 46), ViewModelKt.getViewModelScope(c23154Ay6), 3);
                                }
                            }
                        } else {
                            psiToolQueryPlan = ((C22606AoP) c0wc4.getValue()).A03;
                            if (metaAiVoiceState != null) {
                                str5 = metaAiVoiceState.envelopedOutput;
                                if (str5 == null) {
                                    visualCanvas = ((C22606AoP) c23154Ay6.A0X.getValue()).A02;
                                    do {
                                        value2 = c0wc4.getValue();
                                        c22606AoP = (C22606AoP) value2;
                                        if (metaAiVoiceState == null) {
                                        }
                                    } while (!c0wc4.AH4(value2, C22606AoP.A00(visualCanvas2, psiToolQueryPlan, null, cz4A012, cz4A01, cz5, cqbA00, c26217CYz, c28551Dcf, c22606AoP, null, null, null, string, num, str, str2, str11, str3, str4, i, -1947042240, 45, false, z3, z4, false, false, false, false, false, false, false)));
                                    if (c4ct instanceof BWA) {
                                    }
                                    bwa = new BWA();
                                    bwa.A02 = false;
                                    bwa.A03 = true;
                                    bwa.A04 = false;
                                    bwa.A00 = null;
                                    bwa.A01 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (C24750yX.areEqual(c4ct, bwa)) {
                                    }
                                    if (metaAiVoiceState == null) {
                                    }
                                }
                            }
                        }
                    } else {
                        str15 = null;
                    }
                    str11 = str15;
                    if (str10 != null) {
                    }
                    c23154Ay6.A05 = r92;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    arrayList2 = null;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    if (r92 != 0) {
                        imagineViewModel = genAIViewModels3.imagineViewModel;
                        if (imagineViewModel != null) {
                            reelsViewModel = genAIViewModels3.reelsViewModel;
                            if (reelsViewModel != null) {
                                searchViewModel = genAIViewModels3.searchViewModel;
                                if (searchViewModel != null) {
                                    boolean zA1S2 = AnonymousClass001.A1S(str7);
                                    C29067Dmc c29067Dmc2 = new C29067Dmc(c23154Ay6, 11);
                                    ?? A0D2 = 0;
                                    A0D2 = 0;
                                    sourceItemArr = searchViewModel.sources;
                                    if (sourceItemArr != null) {
                                        strArr = searchViewModel.faviconUri;
                                        if (strArr != null) {
                                        }
                                        sourceItemArr2 = searchViewModel.sources;
                                        if (sourceItemArr2 != null) {
                                        }
                                        C28551Dcf c28551Dcf22 = new C28551Dcf();
                                        c28551Dcf22.A00 = str7;
                                        c28551Dcf22.A04 = zA1S2;
                                        c28551Dcf22.A03 = c29067Dmc2;
                                        c28551Dcf22.A01 = A0D2;
                                        c28551Dcf22.A02 = arrayList2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c28551Dcf = c28551Dcf22;
                                    }
                                }
                            }
                        }
                    }
                    if (c28551Dcf != null) {
                    }
                    if (c28551Dcf instanceof C28552Dcg) {
                        LLMResponse lLMResponse22 = c23154Ay6.A05;
                        if (str10 == null) {
                            newMemoryArr = memoryUpdate.addedMemories;
                            z = true;
                            if (newMemoryArr == null) {
                                z = false;
                                MemoryDisclosure memoryDisclosure2 = memoryUpdateViewModel.memoryDisclosure;
                                if (memoryDisclosure2 != null) {
                                }
                                c26217CYz = new C26217CYz();
                                c26217CYz.A01 = z;
                                c26217CYz.A00 = str30;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                CZ4 cz4A013 = C23154Ay6.A01(lLMResponse22, "ai_studio_memory_update");
                                CZ4 cz4A0122 = C23154Ay6.A01(c23154Ay6.A05, "ai_studio_memory_disclosure");
                                lLMResponse = c23154Ay6.A05;
                                cz5 = null;
                                if (lLMResponse != null) {
                                    String strValueOf4 = String.valueOf(str6);
                                    String strValueOf22 = String.valueOf(transparencyViewModel.ctaText);
                                    String strValueOf32 = String.valueOf(transparencyViewModel.ctaUrl);
                                    AbstractC93764aE.A0j(1, strValueOf4, strValueOf22, strValueOf32);
                                    cz5 = new CZ5();
                                    cz5.A00 = strValueOf4;
                                    cz5.A01 = strValueOf22;
                                    cz5.A02 = strValueOf32;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                if (str11 != null) {
                                    c23154Ay6.A0E.A02 = true;
                                    string = ((C22606AoP) c0wc4.getValue()).A0E;
                                    boolean z72 = ((C22606AoP) c0wc4.getValue()).A0Z;
                                    z2 = cz8.A03;
                                    if (str10 != null) {
                                        string = c23154Ay6.A00.getString(z2 ? 2132026804 : 2132026806);
                                        if (C24750yX.areEqual(cqbA00, c25869CHp)) {
                                        }
                                    } else {
                                        string = c23154Ay6.A00.getString(z2 ? 2132026804 : 2132026806);
                                        if (C24750yX.areEqual(cqbA00, c25869CHp)) {
                                        }
                                    }
                                }
                            } else {
                                z = false;
                                MemoryDisclosure memoryDisclosure22 = memoryUpdateViewModel.memoryDisclosure;
                                if (memoryDisclosure22 != null) {
                                }
                                c26217CYz = new C26217CYz();
                                c26217CYz.A01 = z;
                                c26217CYz.A00 = str30;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                CZ4 cz4A0132 = C23154Ay6.A01(lLMResponse22, "ai_studio_memory_update");
                                CZ4 cz4A01222 = C23154Ay6.A01(c23154Ay6.A05, "ai_studio_memory_disclosure");
                                lLMResponse = c23154Ay6.A05;
                                cz5 = null;
                                if (lLMResponse != null) {
                                }
                                if (str11 != null) {
                                }
                            }
                        } else {
                            newMemoryArr = memoryUpdate.addedMemories;
                            z = true;
                            if (newMemoryArr == null) {
                            }
                        }
                    }
                } else {
                    str14 = null;
                }
                str10 = str14;
                String str152 = ((C22606AoP) c0wc4.getValue()).A0G;
                if (str10 != null) {
                    if (str11 == null) {
                        str11 = str152;
                    }
                    if (str10 != null) {
                    }
                    c23154Ay6.A05 = r92;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    arrayList2 = null;
                    c28551Dcf = null;
                    c28551Dcf = null;
                    if (r92 != 0) {
                    }
                    if (c28551Dcf != null) {
                    }
                    if (c28551Dcf instanceof C28552Dcg) {
                    }
                }
                break;
            case 1:
                C0AY c0ay = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                    break;
                } else {
                    C0AX.A01(obj);
                    AnonymousClass188 anonymousClass188 = new AnonymousClass188(new C29060DmT(1, null), new InterfaceC17500kW[]{(InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A01).A0D.getValue(), (InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A01).A0F.getValue(), AbstractC22355AkG.A0h((MetaAiRsysSdkRealTimeSession) this.A01).A08, AbstractC22355AkG.A0h((MetaAiRsysSdkRealTimeSession) this.A01).A07}, 3);
                    C28963Djh c28963Djh = new C28963Djh((LifecycleOwner) this.A04, (C2ON) this.A03, (C23154Ay6) this.A06, this.A07, (Function1) this.A05, this.A02, this.A08);
                    this.A00 = 1;
                    if (anonymousClass188.collect(c28963Djh, this) == c0ay) {
                        return c0ay;
                    }
                }
                break;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                C23154Ay6 c23154Ay62 = (C23154Ay6) this.A06;
                long j3 = C23154Ay6.A0k;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c23154Ay62.A04;
                if (metaAiRsysSdkRealTimeSession != null) {
                    AbstractC42681u7.A02(null, null, new C29035Dlx(metaAiRsysSdkRealTimeSession, c23154Ay62, this.A04, this.A05, this.A03, this.A07, null, 1, this.A02, this.A08), c4d0, 3);
                    AbstractC42681u7.A02(null, null, new C36497HVq(metaAiRsysSdkRealTimeSession, c23154Ay62, (InterfaceC09350Kg) null, 39), c4d0, 3);
                    AbstractC42681u7.A02(null, null, new C36497HVq(metaAiRsysSdkRealTimeSession, c23154Ay62, (InterfaceC09350Kg) null, 40), c4d0, 3);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29035Dlx(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, InterfaceC09350Kg interfaceC09350Kg, int i, long j, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1455$t = i;
        this.A01 = obj;
        this.A06 = obj2;
        this.A02 = j;
        this.A04 = obj3;
        this.A05 = obj4;
        this.A08 = z;
        this.A03 = obj5;
        this.A07 = str;
    }
}
