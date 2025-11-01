package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.S8d */
/* loaded from: classes11.dex */
public final class C56453S8d extends C4K7 {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public TAS A03;
    public Se4 A04;
    public C57211Sit A05;
    public TAU A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public FNA A09;
    public ImmutableList A0A;
    public User A0B;

    public void A0J(User user) {
        this.A0B = user;
        Se4 se4 = this.A04;
        ThreadKey threadKey = this.A07;
        ThreadSummary threadSummary = this.A08;
        C0X0 c0x0 = this.A01;
        FNA fna = this.A09;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ((MigColorScheme) AbstractC272018e.A09(se4.A00, 66203)).B7P();
        C24750yX.A0G(user, 1);
        C58944TfS c58944TfS = new C58944TfS();
        c58944TfS.A00 = user;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c58944TfS);
        if (user.A0D() && threadKey != null && user.A02() == C2MA.NOT_BLOCKED) {
            TfT tfT = new TfT();
            tfT.A00 = threadKey;
            tfT.A01 = user;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) tfT);
        }
        C24750yX.A0G(fna, 5);
        C58945TfU c58945TfU = new C58945TfU();
        c58945TfU.A03 = user;
        c58945TfU.A01 = threadSummary;
        c58945TfU.A00 = c0x0;
        c58945TfU.A02 = fna;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c58945TfU);
        this.A0A = builder.build();
        A07();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        ((C56455S8f) c44c).A00.ABa((InterfaceC60071U6g) this.A0A.get(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        C58817TdB c58817TdB;
        U87 c58947TfW;
        C58951Tfa c58951Tfa;
        Integer num;
        C57211Sit c57211Sit = this.A05;
        FbUserSession fbUserSession = this.A02;
        int iIntValue = C0RG.A00(5)[i].intValue();
        if (iIntValue == 0) {
            Context context = viewGroup.getContext();
            c57211Sit.A06.get();
            C34447GSv c34447GSv = new C34447GSv(fbUserSession, c57211Sit.A00);
            c58817TdB = new C58817TdB(viewGroup);
            c58817TdB.A02.setTextColor(((MigColorScheme) c57211Sit.A02.get()).B7S());
            c58947TfW = new C58947TfW(context, fbUserSession, c57211Sit, c34447GSv);
        } else {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    num = C0RG.A00;
                } else {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            throw AnonymousClass001.A0L("Unknown View Type");
                        }
                        C24750yX.A0G(viewGroup, 1);
                        C58816TdA c58816TdA = new C58816TdA();
                        C53G c53gA00 = C53T.A00(C53F.A0P);
                        ((HTF) c53gA00).A05 = C53V.A05;
                        c53gA00.A01(InterfaceC84623wX.A01);
                        c58816TdA.A02 = new C53F(c53gA00);
                        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e03be, viewGroup, false);
                        c58816TdA.A00 = viewInflate;
                        c58816TdA.A01 = (ImageView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b121d);
                        c58816TdA.A03 = (BetterTextView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b171b);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58816TdA.A03.setTextColor(((MigColorScheme) c57211Sit.A02.get()).B7S());
                        C58946TfV c58946TfV = new C58946TfV(c57211Sit);
                        C58950TfZ c58950TfZ = new C58950TfZ();
                        c58950TfZ.A01 = c58816TdA;
                        c58950TfZ.A00 = c58946TfV;
                        c58951Tfa = c58950TfZ;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        List list = C44C.A0J;
                        C56455S8f c56455S8f = new C56455S8f(c58951Tfa.BNo());
                        c56455S8f.A00 = c58951Tfa;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c56455S8f;
                    }
                    num = C0RG.A01;
                }
                C18P.A1I(viewGroup, num);
                Sf7 sf7 = new Sf7();
                Context context2 = viewGroup.getContext();
                View viewInflate2 = LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e03bc, viewGroup, false);
                sf7.A01 = viewInflate2;
                View viewA02 = AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b06e8);
                sf7.A00 = viewA02;
                ViewGroup.LayoutParams layoutParams = viewA02.getLayoutParams();
                if (layoutParams == null) {
                    throw AnonymousClass001.A0O();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190004);
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(2132344832);
                if (num == C0RG.A00) {
                    marginLayoutParams.setMargins(0, dimensionPixelOffset, 0, 0);
                } else {
                    if (num != C0RG.A01) {
                        throw AnonymousClass001.A0P("Incorrect Divider Type");
                    }
                    marginLayoutParams.setMargins(0, dimensionPixelOffset, 0, dimensionPixelOffset2);
                }
                viewA02.setLayoutParams(marginLayoutParams);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C58949TfY c58949TfY = new C58949TfY();
                c58949TfY.A00 = sf7;
                c58951Tfa = c58949TfY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                List list2 = C44C.A0J;
                C56455S8f c56455S8f2 = new C56455S8f(c58951Tfa.BNo());
                c56455S8f2.A00 = c58951Tfa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c56455S8f2;
            }
            Context context3 = viewGroup.getContext();
            c57211Sit.A06.get();
            C34447GSv c34447GSv2 = new C34447GSv(fbUserSession, c57211Sit.A00);
            c58817TdB = new C58817TdB(viewGroup);
            c58817TdB.A02.setTextColor(((MigColorScheme) c57211Sit.A02.get()).B7S());
            c58947TfW = new C58948TfX(context3, fbUserSession, c57211Sit, c34447GSv2);
        }
        C58951Tfa c58951Tfa2 = new C58951Tfa();
        c58951Tfa2.A01 = c58817TdB;
        c58951Tfa2.A00 = c58947TfW;
        c58951Tfa = c58951Tfa2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list22 = C44C.A0J;
        C56455S8f c56455S8f22 = new C56455S8f(c58951Tfa.BNo());
        c56455S8f22.A00 = c58951Tfa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56455S8f22;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A0A.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Integer num;
        E e = this.A0A.get(i);
        if (e instanceof TfT) {
            num = C0RG.A01;
        } else if (e instanceof C58945TfU) {
            num = C0RG.A00;
        } else {
            if (!(e instanceof C58944TfS)) {
                throw AnonymousClass001.A0L("Unknown View Type");
            }
            num = C0RG.A0Y;
        }
        return num.intValue();
    }
}
