package p000X;

import android.content.Context;
import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.common.util.TriState;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nhf */
/* loaded from: classes9.dex */
public final class C49155Nhf implements InterfaceC50562OYs {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final ImmutableList A05;

    public C49155Nhf(int i) {
    }

    @Override // p000X.InterfaceC50562OYs
    public ImmutableList AYa() {
        return this.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x004a  */
    @Override // p000X.InterfaceC50562OYs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Aec(NE8 ne8) {
        int i;
        int i2;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (((C48666NFs) this.A02.get()).A02(C1BN.A06(C18Q.A09()))) {
            if (ne8 == null || ne8.A06 == null || !C18N.A1X(C1CO.A08(), 36322435343338368L)) {
                i = 2132025996;
                if (C18N.A1X(C1CO.A08(), 36314725878473477L)) {
                    i = 2132019445;
                }
            } else {
                i = 2132019444;
            }
            String str = ChooserOption.A08;
            if (ne8 == null || ne8.A06 == null) {
                i2 = 2132019477;
                EnumC46610MHs enumC46610MHs = EnumC46610MHs.A0N;
                ChooserOption chooserOption = new ChooserOption();
                chooserOption.A02 = i;
                chooserOption.A01 = i2;
                chooserOption.A04 = str;
                chooserOption.A03 = enumC46610MHs;
                chooserOption.A05 = false;
                chooserOption.A00 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) chooserOption);
                if (TriState.YES.equals(this.A01.get()) && this.A00.get() != null && !EndToEnd.A05()) {
                    String str2 = ChooserOption.A07;
                    EnumC46610MHs enumC46610MHs2 = EnumC46610MHs.A0P;
                    ChooserOption chooserOption2 = new ChooserOption();
                    chooserOption2.A02 = 2132019458;
                    chooserOption2.A01 = 2132019443;
                    chooserOption2.A04 = str2;
                    chooserOption2.A03 = enumC46610MHs2;
                    chooserOption2.A05 = false;
                    chooserOption2.A00 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) chooserOption2);
                    String strA00 = AbstractC22351AkC.A00(684);
                    EnumC46610MHs enumC46610MHs3 = EnumC46610MHs.A0R;
                    ChooserOption chooserOption3 = new ChooserOption();
                    chooserOption3.A02 = 2132019480;
                    chooserOption3.A01 = 2132019480;
                    chooserOption3.A04 = strA00;
                    chooserOption3.A03 = enumC46610MHs3;
                    chooserOption3.A05 = false;
                    chooserOption3.A00 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) chooserOption3);
                }
            } else {
                i2 = 0;
                if (!C18N.A1X(C1CO.A08(), 36322435343338368L)) {
                }
                EnumC46610MHs enumC46610MHs4 = EnumC46610MHs.A0N;
                ChooserOption chooserOption4 = new ChooserOption();
                chooserOption4.A02 = i;
                chooserOption4.A01 = i2;
                chooserOption4.A04 = str;
                chooserOption4.A03 = enumC46610MHs4;
                chooserOption4.A05 = false;
                chooserOption4.A00 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) chooserOption4);
                if (TriState.YES.equals(this.A01.get())) {
                    String str22 = ChooserOption.A07;
                    EnumC46610MHs enumC46610MHs22 = EnumC46610MHs.A0P;
                    ChooserOption chooserOption22 = new ChooserOption();
                    chooserOption22.A02 = 2132019458;
                    chooserOption22.A01 = 2132019443;
                    chooserOption22.A04 = str22;
                    chooserOption22.A03 = enumC46610MHs22;
                    chooserOption22.A05 = false;
                    chooserOption22.A00 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) chooserOption22);
                    String strA002 = AbstractC22351AkC.A00(684);
                    EnumC46610MHs enumC46610MHs32 = EnumC46610MHs.A0R;
                    ChooserOption chooserOption32 = new ChooserOption();
                    chooserOption32.A02 = 2132019480;
                    chooserOption32.A01 = 2132019480;
                    chooserOption32.A04 = strA002;
                    chooserOption32.A03 = enumC46610MHs32;
                    chooserOption32.A05 = false;
                    chooserOption32.A00 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) chooserOption32);
                }
            }
        }
        return builder.build();
    }

    @Override // p000X.InterfaceC50562OYs
    public String Afl() {
        AbstractC93764aE.A0i();
        return C18N.A1X(C1CO.A08(), 36315670769575893L) ? "483760796160443" : "193504272944704";
    }

    @Override // p000X.InterfaceC50562OYs
    public String Aig() {
        this.A03.get();
        return "http://m.facebook.com/about/privacy";
    }

    @Override // p000X.InterfaceC50562OYs
    public String BAF() {
        return "https://www.facebook.com/help/186570224871049?ref=fb4a_bug_reporter";
    }

    @Override // p000X.InterfaceC50562OYs
    public boolean BAV() {
        AbstractC93764aE.A0i();
        return true;
    }

    @Override // p000X.InterfaceC50562OYs
    public boolean BE5() {
        return true;
    }

    @Override // p000X.InterfaceC50562OYs
    public Boolean BWO() {
        this.A03.get();
        return C18N.A0g();
    }

    @Override // p000X.InterfaceC50562OYs
    public Boolean BYz() {
        return AbstractC22353AkE.A0q(C18N.A1X(C18N.A0N(this.A04), 18310248741754660L));
    }

    public C49155Nhf() {
        this.A04 = ECG.A0M();
        this.A03 = AbstractC93744aC.A0I(82353);
        this.A02 = C271918d.A00(98759);
        this.A01 = C271918d.A00(66263);
        this.A00 = AbstractC93744aC.A0I(100718);
        Context contextA00 = FbInjector.A00();
        AbstractC272018e.A05(147467);
        C24750yX.A0G(contextA00, 0);
        String string = contextA00.getString(2132019442);
        CategoryInfo categoryInfo = new CategoryInfo();
        categoryInfo.A01 = string;
        categoryInfo.A03 = string;
        categoryInfo.A00 = 113186105514995L;
        categoryInfo.A05 = true;
        categoryInfo.A02 = "";
        categoryInfo.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = AbstractC93734aB.A0y(categoryInfo);
    }
}
