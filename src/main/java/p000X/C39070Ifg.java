package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Ifg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39070Ifg extends AbstractC39072Ifi {
    public int A00;
    public C35261ff A01;
    public ImmutableList A02;
    public boolean A03;
    public boolean A04;

    public static int A00(C39070Ifg c39070Ifg) {
        if (c39070Ifg.A03() == null) {
            return -1;
        }
        return c39070Ifg.A03().A00;
    }

    @Override // p000X.AbstractC39072Ifi
    public boolean A02() {
        return (((AbstractC39072Ifi) this).A01 ^ true) || this.A00 != -1;
    }

    public JS4 A03() {
        C4GG it = this.A02.iterator();
        while (it.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(it);
            if (js4A11.A00 == this.A00) {
                return js4A11;
            }
        }
        return null;
    }

    public void A04(int i) {
        C4GG it = this.A02.iterator();
        while (it.hasNext()) {
            if (AbstractC36435HSq.A11(it).A00 == i) {
                this.A00 = i;
                return;
            }
        }
        this.A01.A00("remix_survey_option_selection_failure");
        if (this.A04) {
            throw AnonymousClass001.A0L("Survey Remix:Selected Option Code is Invalid");
        }
    }
}
