package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.GenAIViewModels;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.LLMResponse;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MemoryNotificationsData;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MemoryNotificationsViewModel;
import com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$startVoiceSession$3;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.voicecard.conversationstarters.impl.data.MetaAiConversationStartersRepository;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ay6 */
/* loaded from: classes6.dex */
public final class C23154Ay6 extends ViewModel {
    public static final long A0k = AbstractC065506r.A02(C06q.A08, 1);
    public Context A00;
    public C273418w A01;
    public InterfaceC30131E9r A02;
    public BRT A03;
    public MetaAiRsysSdkRealTimeSession A04;
    public LLMResponse A05;
    public AnonymousClass473 A06;
    public CT6 A07;
    public C27477Cvm A08;
    public MetaAiCustomizationRepository A09;
    public C27478Cvn A0A;
    public C41803Jns A0B;
    public MetaAILoggingParams A0C;
    public C26092CRl A0D;
    public MetaAiConversationStartersRepository A0E;
    public C27479Cvo A0F;
    public String A0G;
    public InterfaceC09530Lf A0H;
    public Function0 A0I;
    public Function0 A0J;
    public Function0 A0K;
    public Function0 A0L;
    public Function0 A0M;
    public Function0 A0N;
    public Function0 A0O;
    public Function3 A0P;
    public InterfaceC880948m A0Q;
    public InterfaceC880948m A0R;
    public InterfaceC17500kW A0S;
    public InterfaceC12030Wt A0T;
    public C0WC A0U;
    public C0WC A0V;
    public C0WF A0W;
    public C0WF A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;

    public static final SpannableString A00(LifecycleOwner lifecycleOwner, C23154Ay6 c23154Ay6, Function1 function1, long j, boolean z) {
        Context context = c23154Ay6.A00;
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        c0dkA0H.A03(context.getString(2132020948));
        c0dkA0H.A03(" ");
        c0dkA0H.A05(new C23036Avp(lifecycleOwner, c23154Ay6, null, function1, j, z), 33);
        return AbstractC22359AkK.A0C(c0dkA0H, context.getString(2132020717));
    }

    public static final CZ4 A01(LLMResponse lLMResponse, String str) {
        GenAIViewModels genAIViewModels;
        MemoryNotificationsViewModel memoryNotificationsViewModel;
        MemoryNotificationsData[] memoryNotificationsDataArr;
        if (lLMResponse == null || (genAIViewModels = lLMResponse.genAIViewModels) == null || (memoryNotificationsViewModel = genAIViewModels.memoryNotificationsViewModel) == null || (memoryNotificationsDataArr = memoryNotificationsViewModel.memoryNotificationsData) == null) {
            return null;
        }
        for (MemoryNotificationsData memoryNotificationsData : memoryNotificationsDataArr) {
            if (C24750yX.areEqual(memoryNotificationsData.identifier, str)) {
                String str2 = memoryNotificationsData.adminText;
                String str3 = memoryNotificationsData.ctaText;
                String str4 = memoryNotificationsData.ctaUrl;
                CZ4 cz4 = new CZ4();
                cz4.A00 = str2;
                cz4.A01 = str3;
                cz4.A02 = str4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cz4;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(LifecycleOwner lifecycleOwner, C2ON c2on, BRT brt, C23154Ay6 c23154Ay6, Boolean bool, Boolean bool2, Long l, String str, String str2, String str3, Function1 function1, long j, boolean z, boolean z2, boolean z3) {
        Object value;
        C22606AoP c22606AoP;
        C25867CHn c25867CHn;
        String string;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        C24750yX.A0G(lifecycleOwner, 1);
        C18O.A1L(str, 2, function1);
        InterfaceC880948m interfaceC880948m = c23154Ay6.A0R;
        if (interfaceC880948m != null && interfaceC880948m.BV1()) {
            C78333kU.A00.A03("MetaAiVoiceSessionViewModel", "Voice session is already active");
            return;
        }
        C24750yX.A0G(c23154Ay6.A06, 0);
        C0WC c0wc = c23154Ay6.A0V;
        do {
            value = c0wc.getValue();
            c22606AoP = (C22606AoP) value;
            c25867CHn = C25867CHn.A00;
            string = c23154Ay6.A00.getString(2132026838);
            if (z2) {
                zBooleanValue = c22606AoP.A0U;
            } else if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
                zBooleanValue2 = bool2 == null ? bool2.booleanValue() : false;
            }
            if (z2) {
                zBooleanValue2 = c22606AoP.A0Q;
            } else if (bool2 == null) {
            }
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, c25867CHn, null, null, c22606AoP, null, null, null, string, null, null, null, null, null, null, 0, -4529, StringTreeSet.OFFSET_BASE_ENCODING, false, zBooleanValue, zBooleanValue2, false, false, false, false, false, false, false)));
        BRT brt2 = null;
        if (brt != null) {
            String strA00 = brt.A03;
            if (strA00 == null) {
                strA00 = null;
            } else if (c23154Ay6.A0j) {
                strA00 = AbstractC93724aA.A00(93);
            }
            Boolean bool3 = brt.A02;
            if (bool3 == null) {
                bool3 = null;
            } else if (c23154Ay6.A0j) {
                bool3 = false;
            }
            String str4 = brt.A04;
            if (str4 == null || c23154Ay6.A0j) {
                str4 = null;
            }
            String str5 = brt.A05;
            if (str5 == null || c23154Ay6.A0j) {
                str5 = null;
            }
            String str6 = brt.A0B;
            String str7 = brt.A0C;
            String str8 = brt.A06;
            String str9 = brt.A0D;
            String str10 = brt.A0A;
            String str11 = brt.A09;
            String str12 = brt.A08;
            String str13 = brt.A07;
            int i = brt.A00;
            String str14 = brt.A0E;
            C2ON c2on2 = brt.A01;
            boolean z4 = brt.A0F;
            C24750yX.A0G(str6, 0);
            C24750yX.A0G(c2on2, 14);
            brt2 = new BRT(c2on2, bool3, str6, str7, str8, str9, str10, strA00, str11, str4, str5, str12, str13, str14, i, z4);
        }
        InterfaceC30131E9r interfaceC30131E9r = c23154Ay6.A02;
        C27477Cvm c27477Cvm = c23154Ay6.A08;
        D9q d9q = ((MessengerMetaAiRealTimeSessionController) interfaceC30131E9r).A09;
        if (d9q != null) {
            d9q.A0A = AbstractC93734aB.A1C(c27477Cvm);
        }
        c23154Ay6.A0R = AbstractC42681u7.A02(null, c23154Ay6.A0H, new MetaAiVoiceSessionViewModel$startVoiceSession$3(lifecycleOwner, c2on, brt2, c23154Ay6, l, str2, str, str3, null, null, null, null, null, null, function1, j, z3, z), ViewModelKt.getViewModelScope(c23154Ay6), 2);
        c23154Ay6.A0j = true;
    }

    public static final void A03(C23154Ay6 c23154Ay6) {
        Object value;
        C25865CHl c25865CHl;
        c23154Ay6.A05 = null;
        C0WC c0wc = c23154Ay6.A0V;
        do {
            value = c0wc.getValue();
            c25865CHl = new C25865CHl();
            c25865CHl.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, c25865CHl, null, null, (C22606AoP) value, null, null, null, null, C0RG.A01, null, null, null, null, null, 0, -1074106480, 27, false, false, false, false, false, false, false, false, false, false)));
        c23154Ay6.A0E.A02 = false;
    }

    public static final void A04(C23154Ay6 c23154Ay6, String str) {
        Object value;
        c23154Ay6.A0E.A02 = true;
        c23154Ay6.A0N.invoke();
        C0WC c0wc = c23154Ay6.A0V;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, str, null, 0, -73, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A05() {
        A03(this);
        InterfaceC880948m interfaceC880948m = this.A0R;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0R = null;
        if (this.A04 != null) {
            this.A0Q = this.A0a ? AbstractC42681u7.A02(null, null, new C43334Kdb(this, null, 17), C102934rL.A00, 3) : null;
        }
    }

    public final void A06() {
        Object value;
        C0WC c0wc = this.A0V;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, 0, -33554433, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, true, false, false, false)));
    }

    public final void A07(LifecycleOwner lifecycleOwner, Function1 function1) {
        Object value;
        C25864CHk c25864CHk;
        Context context;
        C0DK c0dkA0H;
        C18P.A1I(lifecycleOwner, function1);
        C27479Cvo c27479Cvo = this.A0F;
        if (c27479Cvo != null) {
            c27479Cvo.A00((short) 3);
        }
        C0WC c0wc = this.A0V;
        do {
            value = c0wc.getValue();
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 1);
            c25864CHk = new C25864CHk();
            c25864CHk.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            context = this.A00;
            c0dkA0H = AbstractC165637oT.A0H(context);
            c0dkA0H.A03(context.getString(2132029137));
            c0dkA0H.A03(" ");
            c0dkA0H.A05(new C23031Avk(9, this, function1, lifecycleOwner), 33);
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, c25864CHk, null, null, (C22606AoP) value, null, null, null, AbstractC22359AkK.A0C(c0dkA0H, context.getString(2132029138)), null, null, null, null, null, null, 0, -49, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A08(CK0 ck0) {
        Object value;
        C24750yX.A0G(ck0, 0);
        C0WC c0wc = this.A0V;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, ck0, null, null, null, null, null, null, null, null, null, 0, -1048577, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A09(String str) {
        C24750yX.A0G(str, 0);
        D9q d9q = ((MessengerMetaAiRealTimeSessionController) this.A02).A09;
        if (d9q != null) {
            d9q.A09 = str;
            D9q.A03(d9q, true);
            Context contextA00 = FbInjector.A00();
            Intent intentA0E = C18N.A0E(FbInjector.A00(), MainActivity.class);
            intentA0E.putExtra(AbstractC76793hO.A00(118), true);
            AbstractC10200Or.A09(contextA00, intentA0E);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        if (this.A0d) {
            A05();
        }
    }
}
