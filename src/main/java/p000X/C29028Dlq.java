package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptActionSheetFragment;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29028Dlq extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1448$t = 0;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public boolean A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29028Dlq(LifecycleOwner lifecycleOwner, C23154Ay6 c23154Ay6, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j, boolean z) {
        super(2, interfaceC09350Kg);
        this.A05 = c23154Ay6;
        this.A01 = j;
        this.A02 = lifecycleOwner;
        this.A03 = function1;
        this.A04 = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f1448$t == 0) {
            return new C29028Dlq((C27365CtU) this.A05, interfaceC09350Kg);
        }
        return new C29028Dlq((LifecycleOwner) this.A02, (C23154Ay6) this.A05, interfaceC09350Kg, (Function1) this.A03, this.A01, this.A04);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29028Dlq) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        boolean z;
        long j;
        Number numberA0i;
        Object value;
        C25864CHk c25864CHk;
        if (this.f1448$t == 0) {
            C0AY c0ay = C0AY.A02;
            if (this.A00 != 0) {
                j = this.A01;
                z = this.A04;
                numberA0i = (Number) this.A03;
                C0AX.A01(obj);
            } else {
                C0AX.A01(obj);
                C26557Cff c26557Cff = NotePromptActionSheetFragment.A01;
                C27365CtU c27365CtU = (C27365CtU) this.A05;
                z = c27365CtU.A09;
                NotePrompt notePrompt = c27365CtU.A06;
                j = notePrompt.A03;
                User user = notePrompt.A06;
                numberA0i = AbstractC22357AkI.A0i(user);
                Context context = c27365CtU.A00;
                this.A02 = c26557Cff;
                this.A03 = numberA0i;
                this.A04 = z;
                this.A01 = j;
                this.A00 = 1;
                obj = C5L7.A00(((C112695Px) C273318u.A05(context, 82912)).A04(c27365CtU.A03, user, false), this);
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            ThreadKey threadKey = (ThreadKey) obj;
            C24750yX.A0G(threadKey, 3);
            NotePromptActionSheetFragment notePromptActionSheetFragment = new NotePromptActionSheetFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("is_prompt_owner", z);
            bundleA0G.putLong("prompt_id", j);
            if (numberA0i != null) {
                AbstractC22353AkE.A19(bundleA0G, numberA0i, "owner_id");
            }
            AbstractC22364AkP.A0o(bundleA0G, threadKey);
            notePromptActionSheetFragment.setArguments(bundleA0G);
            C0X0 c0x0 = ((C27365CtU) this.A05).A01;
            C24750yX.A0G(c0x0, 0);
            AbstractC22359AkK.A1B(notePromptActionSheetFragment, c0x0, "NotePromptActionSheetFragment");
        } else {
            if (this.A00 != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            C23154Ay6 c23154Ay6 = (C23154Ay6) this.A05;
            long j2 = this.A01;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A02;
            Function1 function1 = (Function1) this.A03;
            boolean z2 = this.A04;
            long j3 = C23154Ay6.A0k;
            C27479Cvo c27479Cvo = c23154Ay6.A0F;
            if (c27479Cvo != null) {
                c27479Cvo.A00((short) 3);
            }
            C0WC c0wc = c23154Ay6.A0V;
            do {
                value = c0wc.getValue();
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 1);
                c25864CHk = new C25864CHk();
                c25864CHk.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, c25864CHk, null, null, (C22606AoP) value, null, null, null, C23154Ay6.A00(lifecycleOwner, c23154Ay6, function1, j2, z2), null, null, null, null, null, null, 0, -49, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29028Dlq(C27365CtU c27365CtU, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A05 = c27365CtU;
    }
}
