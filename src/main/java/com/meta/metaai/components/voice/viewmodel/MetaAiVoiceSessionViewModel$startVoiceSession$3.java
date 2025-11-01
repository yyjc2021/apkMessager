package com.meta.metaai.components.voice.viewmodel;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC26055CPy;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC63382tr;
import p000X.AbstractC75223cg;
import p000X.AnonymousClass001;
import p000X.BRT;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0NX;
import p000X.C0WC;
import p000X.C18O;
import p000X.C22606AoP;
import p000X.C23154Ay6;
import p000X.C23900BQd;
import p000X.C24750yX;
import p000X.C25814CEa;
import p000X.C273418w;
import p000X.C29018DlN;
import p000X.C29028Dlq;
import p000X.C29035Dlx;
import p000X.C2ON;
import p000X.C43334Kdb;
import p000X.C43749KkX;
import p000X.C4D0;
import p000X.C5U2;
import p000X.CEW;
import p000X.CEX;
import p000X.CEY;
import p000X.CEZ;
import p000X.CUs;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30131E9r;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$startVoiceSession$3", m489f = "MetaAiVoiceSessionViewModel.kt", i = {}, m490l = {328, 348, 394, 410, 420, 431, 442}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MetaAiVoiceSessionViewModel$startVoiceSession$3 extends C0NU implements Function2 {
    public final /* synthetic */ C2ON $aIAgentEntryPoint;
    public final /* synthetic */ String $adId;
    public final /* synthetic */ List $adProductIds;
    public final /* synthetic */ boolean $autoMuteBotWhenVolumeAtMinimum;
    public final /* synthetic */ String $conversationStarterPrompt;
    public final /* synthetic */ String $conversationStarterResponse;
    public final /* synthetic */ String $entryPoint;
    public final /* synthetic */ String $fabAppSessionId;
    public final /* synthetic */ boolean $isMetaAiVideoEnabled;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ long $metaAiId;
    public final /* synthetic */ BRT $newStartSessionMetadata;
    public final /* synthetic */ List $pillProductIds;
    public final /* synthetic */ Function1 $requestPermissions;
    public final /* synthetic */ Long $voiceSessionEntryPointTriggerTimstamp;
    public int label;
    public final /* synthetic */ C23154Ay6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiVoiceSessionViewModel$startVoiceSession$3(LifecycleOwner lifecycleOwner, C2ON c2on, BRT brt, C23154Ay6 c23154Ay6, Long l, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.this$0 = c23154Ay6;
        this.$newStartSessionMetadata = brt;
        this.$entryPoint = str;
        this.$autoMuteBotWhenVolumeAtMinimum = z;
        this.$isMetaAiVideoEnabled = z2;
        this.$requestPermissions = function1;
        this.$metaAiId = j;
        this.$localCallId = str2;
        this.$voiceSessionEntryPointTriggerTimstamp = l;
        this.$adId = str3;
        this.$conversationStarterPrompt = str4;
        this.$conversationStarterResponse = str5;
        this.$adProductIds = list;
        this.$pillProductIds = list2;
        this.$fabAppSessionId = str6;
        this.$lifecycleOwner = lifecycleOwner;
        this.$aIAgentEntryPoint = c2on;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C23154Ay6 c23154Ay6 = this.this$0;
        BRT brt = this.$newStartSessionMetadata;
        String str = this.$entryPoint;
        boolean z = this.$autoMuteBotWhenVolumeAtMinimum;
        boolean z2 = this.$isMetaAiVideoEnabled;
        Function1 function1 = this.$requestPermissions;
        long j = this.$metaAiId;
        String str2 = this.$localCallId;
        Long l = this.$voiceSessionEntryPointTriggerTimstamp;
        String str3 = this.$adId;
        String str4 = this.$conversationStarterPrompt;
        String str5 = this.$conversationStarterResponse;
        List list = this.$adProductIds;
        List list2 = this.$pillProductIds;
        return new MetaAiVoiceSessionViewModel$startVoiceSession$3(this.$lifecycleOwner, this.$aIAgentEntryPoint, brt, c23154Ay6, l, str, str2, str3, str4, str5, this.$fabAppSessionId, list, list2, interfaceC09350Kg, function1, j, z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MetaAiVoiceSessionViewModel$startVoiceSession$3) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (r2 == r3) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0127 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b6  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        AbstractC26055CPy abstractC26055CPy;
        AbstractC75223cg abstractC75223cg;
        Function2 c29028Dlq;
        int i;
        Object objA00;
        C23154Ay6 c23154Ay6;
        LifecycleOwner lifecycleOwner;
        long j;
        Function1 function1;
        boolean z;
        C2ON c2on;
        String str;
        int i2;
        String str2;
        C0WC c0wc;
        Object value;
        String str3;
        Object objDCm = obj;
        C0AY c0ay = C0AY.A02;
        switch (this.label) {
            case 0:
                C0AX.A01(objDCm);
                C23154Ay6 c23154Ay62 = this.this$0;
                if (c23154Ay62.A0Q != null) {
                    long j2 = C23154Ay6.A0k;
                    C43334Kdb c43334Kdb = new C43334Kdb(c23154Ay62, null, 19);
                    this.label = 1;
                    objDCm = C5U2.A01(this, c43334Kdb, AbstractC43451vZ.A00(j2));
                    break;
                }
                C23154Ay6 c23154Ay63 = this.this$0;
                BRT brt = this.$newStartSessionMetadata;
                long j3 = C23154Ay6.A0k;
                c23154Ay63.A03 = brt;
                C22606AoP c22606AoP = (C22606AoP) c23154Ay63.A0V.getValue();
                C23154Ay6 c23154Ay64 = this.this$0;
                InterfaceC30131E9r interfaceC30131E9r = c23154Ay64.A02;
                str3 = this.$entryPoint;
                if (str3 == null) {
                    str3 = "meta_ai_voice_sheet";
                }
                Context context = c23154Ay64.A00;
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23154Ay64);
                boolean z2 = c22606AoP.A0U;
                boolean z3 = c22606AoP.A0Q;
                C23154Ay6 c23154Ay65 = this.this$0;
                boolean z4 = c23154Ay65.A0e;
                boolean z5 = this.$autoMuteBotWhenVolumeAtMinimum;
                boolean z6 = this.$isMetaAiVideoEnabled;
                C43749KkX c43749KkX = new C43749KkX(c23154Ay65, 2);
                Function1 function12 = this.$requestPermissions;
                C24750yX.A0G(function12, 8);
                CEW cew = new CEW();
                ((CUs) cew).A03 = z2;
                ((CUs) cew).A01 = z3;
                ((CUs) cew).A02 = z5;
                ((CUs) cew).A04 = z6;
                ((CUs) cew).A00 = z4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                cew.A06 = z2;
                cew.A05 = z3;
                cew.A02 = z5;
                cew.A03 = z6;
                cew.A04 = z4;
                cew.A00 = c43749KkX;
                cew.A01 = function12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C23154Ay6 c23154Ay66 = this.this$0;
                boolean z7 = c23154Ay66.A0c;
                boolean z8 = c23154Ay66.A0Z;
                boolean z9 = c23154Ay66.A0b;
                long j4 = this.$metaAiId;
                String str4 = this.$localCallId;
                BRT brt2 = this.$newStartSessionMetadata;
                Long l = this.$voiceSessionEntryPointTriggerTimstamp;
                String str5 = this.$adId;
                String str6 = this.$conversationStarterPrompt;
                String str7 = this.$conversationStarterResponse;
                List list = this.$adProductIds;
                List list2 = this.$pillProductIds;
                String str8 = this.$fabAppSessionId;
                C18O.A1N(context, 3, str4);
                C23900BQd c23900BQd = new C23900BQd();
                c23900BQd.A00 = j4;
                c23900BQd.A0A = str3;
                c23900BQd.A01 = context;
                c23900BQd.A0D = viewModelScope;
                c23900BQd.A09 = str4;
                c23900BQd.A02 = cew;
                c23900BQd.A03 = brt2;
                c23900BQd.A0G = z7;
                c23900BQd.A0E = z8;
                c23900BQd.A0F = z9;
                c23900BQd.A04 = l;
                c23900BQd.A05 = str5;
                c23900BQd.A06 = str6;
                c23900BQd.A07 = str7;
                c23900BQd.A0B = list;
                c23900BQd.A0C = list2;
                c23900BQd.A08 = str8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.label = 2;
                objDCm = interfaceC30131E9r.DCm(c23900BQd, this);
                if (objDCm == c0ay) {
                    return c0ay;
                }
                abstractC26055CPy = (AbstractC26055CPy) objDCm;
                if (abstractC26055CPy instanceof CEX) {
                    C23154Ay6 c23154Ay67 = this.this$0;
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = ((CEX) abstractC26055CPy).A00;
                    long j5 = C23154Ay6.A0k;
                    if (metaAiRsysSdkRealTimeSession != null) {
                        c23154Ay67.A0G = metaAiRsysSdkRealTimeSession.A09;
                    }
                    c23154Ay67.A04 = metaAiRsysSdkRealTimeSession;
                    c23154Ay67.A0K.invoke();
                    c23154Ay6 = this.this$0;
                    lifecycleOwner = this.$lifecycleOwner;
                    j = this.$metaAiId;
                    function1 = this.$requestPermissions;
                    z = this.$isMetaAiVideoEnabled;
                    c2on = this.$aIAgentEntryPoint;
                    str = this.$adId;
                    i2 = 3;
                } else {
                    if (!(abstractC26055CPy instanceof CEY)) {
                        if (abstractC26055CPy instanceof CEZ) {
                            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                            abstractC75223cg = AbstractC42631u1.A00;
                            c29028Dlq = new C29018DlN(this.$lifecycleOwner, this.this$0, this.$adId, null, this.$requestPermissions, 0, this.$metaAiId, this.$isMetaAiVideoEnabled);
                            i = 5;
                        } else {
                            boolean z10 = abstractC26055CPy instanceof C25814CEa;
                            AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                            abstractC75223cg = AbstractC42631u1.A00;
                            if (z10) {
                                c29028Dlq = new C29018DlN(this.$lifecycleOwner, this.this$0, this.$adId, null, this.$requestPermissions, 1, this.$metaAiId, this.$isMetaAiVideoEnabled);
                                i = 6;
                            } else {
                                c29028Dlq = new C29028Dlq(this.$lifecycleOwner, this.this$0, null, this.$requestPermissions, this.$metaAiId, this.$isMetaAiVideoEnabled);
                                i = 7;
                            }
                        }
                        this.label = i;
                        objA00 = AbstractC42681u7.A00(this, abstractC75223cg, c29028Dlq);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        return C0Es.A00;
                    }
                    C23154Ay6 c23154Ay68 = this.this$0;
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = ((CEY) abstractC26055CPy).A00;
                    long j6 = C23154Ay6.A0k;
                    if (metaAiRsysSdkRealTimeSession2 != null) {
                        c23154Ay68.A0G = metaAiRsysSdkRealTimeSession2.A09;
                    }
                    c23154Ay68.A04 = metaAiRsysSdkRealTimeSession2;
                    c23154Ay68.A0L.invoke();
                    C23154Ay6 c23154Ay69 = this.this$0;
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession3 = c23154Ay69.A04;
                    if (metaAiRsysSdkRealTimeSession3 != null) {
                        metaAiRsysSdkRealTimeSession3.A03.A01 = 50L;
                    }
                    BRT brt3 = this.$newStartSessionMetadata;
                    if (brt3 != null && (str2 = brt3.A04) != null) {
                        C23154Ay6.A04(c23154Ay69, str2);
                    }
                    c23154Ay6 = this.this$0;
                    lifecycleOwner = this.$lifecycleOwner;
                    j = this.$metaAiId;
                    function1 = this.$requestPermissions;
                    z = this.$isMetaAiVideoEnabled;
                    c2on = this.$aIAgentEntryPoint;
                    str = this.$adId;
                    i2 = 4;
                }
                this.label = i2;
                c0wc = c23154Ay6.A0V;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, c23154Ay6.A07.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0), -790609, StringTreeSet.OFFSET_BASE_ENCODING, true, false, false, false, true, false, false, false, false, false)));
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner.getLifecycle(), Lifecycle.State.STARTED, new C29035Dlx(lifecycleOwner, c2on, c23154Ay6, str, null, function1, j, z), this) != c0ay) {
                    objA00 = C0Es.A00;
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                return c0ay;
            case 1:
                C0AX.A01(objDCm);
                if (!C18O.A1Y(objDCm, true)) {
                    C23154Ay6 c23154Ay610 = this.this$0;
                    long j7 = C23154Ay6.A0k;
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c23154Ay610.A01)).ACl("Timeout waiting for end exisiting call to complete", 337324114);
                    interfaceC09250JqACl.A8c("last_local_call_id", this.this$0.A0G);
                    interfaceC09250JqACl.report();
                }
                C23154Ay6 c23154Ay632 = this.this$0;
                BRT brt4 = this.$newStartSessionMetadata;
                long j32 = C23154Ay6.A0k;
                c23154Ay632.A03 = brt4;
                C22606AoP c22606AoP2 = (C22606AoP) c23154Ay632.A0V.getValue();
                C23154Ay6 c23154Ay642 = this.this$0;
                InterfaceC30131E9r interfaceC30131E9r2 = c23154Ay642.A02;
                str3 = this.$entryPoint;
                if (str3 == null) {
                }
                Context context2 = c23154Ay642.A00;
                C4D0 viewModelScope2 = ViewModelKt.getViewModelScope(c23154Ay642);
                boolean z22 = c22606AoP2.A0U;
                boolean z32 = c22606AoP2.A0Q;
                C23154Ay6 c23154Ay652 = this.this$0;
                boolean z42 = c23154Ay652.A0e;
                boolean z52 = this.$autoMuteBotWhenVolumeAtMinimum;
                boolean z62 = this.$isMetaAiVideoEnabled;
                C43749KkX c43749KkX2 = new C43749KkX(c23154Ay652, 2);
                Function1 function122 = this.$requestPermissions;
                C24750yX.A0G(function122, 8);
                CEW cew2 = new CEW();
                ((CUs) cew2).A03 = z22;
                ((CUs) cew2).A01 = z32;
                ((CUs) cew2).A02 = z52;
                ((CUs) cew2).A04 = z62;
                ((CUs) cew2).A00 = z42;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                cew2.A06 = z22;
                cew2.A05 = z32;
                cew2.A02 = z52;
                cew2.A03 = z62;
                cew2.A04 = z42;
                cew2.A00 = c43749KkX2;
                cew2.A01 = function122;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C23154Ay6 c23154Ay662 = this.this$0;
                boolean z72 = c23154Ay662.A0c;
                boolean z82 = c23154Ay662.A0Z;
                boolean z92 = c23154Ay662.A0b;
                long j42 = this.$metaAiId;
                String str42 = this.$localCallId;
                BRT brt22 = this.$newStartSessionMetadata;
                Long l2 = this.$voiceSessionEntryPointTriggerTimstamp;
                String str52 = this.$adId;
                String str62 = this.$conversationStarterPrompt;
                String str72 = this.$conversationStarterResponse;
                List list3 = this.$adProductIds;
                List list22 = this.$pillProductIds;
                String str82 = this.$fabAppSessionId;
                C18O.A1N(context2, 3, str42);
                C23900BQd c23900BQd2 = new C23900BQd();
                c23900BQd2.A00 = j42;
                c23900BQd2.A0A = str3;
                c23900BQd2.A01 = context2;
                c23900BQd2.A0D = viewModelScope2;
                c23900BQd2.A09 = str42;
                c23900BQd2.A02 = cew2;
                c23900BQd2.A03 = brt22;
                c23900BQd2.A0G = z72;
                c23900BQd2.A0E = z82;
                c23900BQd2.A0F = z92;
                c23900BQd2.A04 = l2;
                c23900BQd2.A05 = str52;
                c23900BQd2.A06 = str62;
                c23900BQd2.A07 = str72;
                c23900BQd2.A0B = list3;
                c23900BQd2.A0C = list22;
                c23900BQd2.A08 = str82;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.label = 2;
                objDCm = interfaceC30131E9r2.DCm(c23900BQd2, this);
                if (objDCm == c0ay) {
                }
                abstractC26055CPy = (AbstractC26055CPy) objDCm;
                if (abstractC26055CPy instanceof CEX) {
                }
                this.label = i2;
                c0wc = c23154Ay6.A0V;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, c23154Ay6.A07.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0), -790609, StringTreeSet.OFFSET_BASE_ENCODING, true, false, false, false, true, false, false, false, false, false)));
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner.getLifecycle(), Lifecycle.State.STARTED, new C29035Dlx(lifecycleOwner, c2on, c23154Ay6, str, null, function1, j, z), this) != c0ay) {
                }
                return c0ay;
            case 2:
                C0AX.A01(objDCm);
                abstractC26055CPy = (AbstractC26055CPy) objDCm;
                if (abstractC26055CPy instanceof CEX) {
                }
                this.label = i2;
                c0wc = c23154Ay6.A0V;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, c23154Ay6.A07.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0), -790609, StringTreeSet.OFFSET_BASE_ENCODING, true, false, false, false, true, false, false, false, false, false)));
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner.getLifecycle(), Lifecycle.State.STARTED, new C29035Dlx(lifecycleOwner, c2on, c23154Ay6, str, null, function1, j, z), this) != c0ay) {
                }
                return c0ay;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C0AX.A01(objDCm);
                return C0Es.A00;
            default:
                throw AnonymousClass001.A0N();
        }
    }
}
