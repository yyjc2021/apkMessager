package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O44 implements Function {

    /* renamed from: $t */
    public final int f2985$t;

    public O44(int i) {
        this.f2985$t = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        InterfaceC50826Oeu interfaceC50826OeuA9h;
        InterfaceC50734OdQ interfaceC50734OdQ;
        InterfaceC50792OeM interfaceC50792OeMAoF;
        switch (this.f2985$t) {
            case 0:
                return new OperationResult(((OperationResult) obj).resultDataString, null);
            case 1:
                return ((OperationResult) obj).A09();
            case 2:
                InterfaceC50737OdT interfaceC50737OdT = (InterfaceC50737OdT) obj;
                if (interfaceC50737OdT == null) {
                    throw AnonymousClass001.A0T("api failed");
                }
                InterfaceC50794OeO interfaceC50794OeOAoG = interfaceC50737OdT.A9m().AoG();
                if (interfaceC50794OeOAoG != null) {
                    InterfaceC50735OdR interfaceC50735OdRAaG = interfaceC50794OeOAoG.AaG();
                    Preconditions.checkNotNull(interfaceC50735OdRAaG);
                    InterfaceC50826Oeu interfaceC50826OeuA9h2 = interfaceC50735OdRAaG.A9h();
                    InterfaceC50793OeN interfaceC50793OeNAoK = interfaceC50794OeOAoG.AoK();
                    if (interfaceC50793OeNAoK != null) {
                        interfaceC50793OeNAoK.AsC();
                        Preconditions.checkNotNull(interfaceC50793OeNAoK.AoM());
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C46981MZb c46981MZbA00 = AbstractC47404MhZ.A00(interfaceC50826OeuA9h2);
                        MPY mpy = new MPY();
                        mpy.A00 = c46981MZbA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return mpy;
                    }
                }
                throw new OKO(0, "", "No FbpayCreateFbpayPin");
            case 3:
                InterfaceC50749Odf interfaceC50749Odf = (InterfaceC50749Odf) obj;
                if (interfaceC50749Odf == null) {
                    throw AnonymousClass001.A0T("Request failed");
                }
                InterfaceC50747Odd interfaceC50747OddAoJ = interfaceC50749Odf.A9q().AoJ();
                if (interfaceC50747OddAoJ == null) {
                    throw new OKO(0, "", "No FbpayEnableFbpayPin");
                }
                if (interfaceC50747OddAoJ.B52() != null) {
                    throw AbstractC47413Mhi.A00("", "Payment Error", interfaceC50747OddAoJ.B52().A9x().Amb());
                }
                return AnonymousClass001.A0K();
            case 4:
                InterfaceC50745Odb interfaceC50745Odb = (InterfaceC50745Odb) obj;
                if (interfaceC50745Odb == null) {
                    throw AnonymousClass001.A0T("Request failed");
                }
                InterfaceC50743OdZ interfaceC50743OdZAoI = interfaceC50745Odb.A9o().AoI();
                if (interfaceC50743OdZAoI == null) {
                    throw new OKO(0, "", "No FbpayDisableFbpayPin");
                }
                if (interfaceC50743OdZAoI.B51() != null) {
                    throw AbstractC47413Mhi.A00("", "Payment Error", interfaceC50743OdZAoI.B51().A9x().Amb());
                }
                return AnonymousClass001.A0K();
            case 5:
                interfaceC50734OdQ = (InterfaceC50734OdQ) obj;
                if (interfaceC50734OdQ == null) {
                    throw AnonymousClass001.A0T("Request failed");
                }
                interfaceC50792OeMAoF = interfaceC50734OdQ.A9l().AoF();
                if (interfaceC50792OeMAoF == null && interfaceC50792OeMAoF.B4z() != null) {
                    throw AbstractC47413Mhi.A00("", "Payment Error", interfaceC50792OeMAoF.B4z().A9x().Amb());
                }
                Preconditions.checkNotNull(interfaceC50792OeMAoF);
                InterfaceC50731OdN interfaceC50731OdNAaF = interfaceC50792OeMAoF.AaF();
                Preconditions.checkNotNull(interfaceC50731OdNAaF);
                interfaceC50826OeuA9h = interfaceC50731OdNAaF.A9h();
                return AbstractC47404MhZ.A00(interfaceC50826OeuA9h);
            case 6:
                interfaceC50734OdQ = (InterfaceC50734OdQ) obj;
                if (interfaceC50734OdQ == null) {
                    throw AnonymousClass001.A0T("Request failed");
                }
                interfaceC50792OeMAoF = interfaceC50734OdQ.A9l().AoF();
                if (interfaceC50792OeMAoF == null) {
                    break;
                }
                Preconditions.checkNotNull(interfaceC50792OeMAoF);
                InterfaceC50731OdN interfaceC50731OdNAaF2 = interfaceC50792OeMAoF.AaF();
                Preconditions.checkNotNull(interfaceC50731OdNAaF2);
                interfaceC50826OeuA9h = interfaceC50731OdNAaF2.A9h();
                return AbstractC47404MhZ.A00(interfaceC50826OeuA9h);
            case 7:
                InterfaceC50741OdX interfaceC50741OdX = (InterfaceC50741OdX) obj;
                if (interfaceC50741OdX == null) {
                    throw AnonymousClass001.A0T("Request failed");
                }
                InterfaceC50740OdW interfaceC50740OdWA9n = interfaceC50741OdX.A9n();
                Preconditions.checkNotNull(interfaceC50740OdWA9n.AoH());
                if (interfaceC50740OdWA9n.AoH().B50() != null) {
                    throw AbstractC47413Mhi.A00("", "Payment Error", interfaceC50740OdWA9n.AoH().B50().A9x().Amb());
                }
                return AnonymousClass001.A0K();
            case 8:
                InterfaceC50751Odh interfaceC50751OdhAoC = ((InterfaceC50753Odj) obj).A9y().AoC();
                Preconditions.checkNotNull(interfaceC50751OdhAoC);
                InterfaceC50750Odg interfaceC50750OdgAaH = interfaceC50751OdhAoC.AaH();
                Preconditions.checkNotNull(interfaceC50750OdgAaH);
                interfaceC50826OeuA9h = interfaceC50750OdgAaH.A9h();
                Preconditions.checkNotNull(interfaceC50826OeuA9h);
                return AbstractC47404MhZ.A00(interfaceC50826OeuA9h);
            case 9:
                Object obj2 = (InterfaceC50659OcD) ((HT4) ((InterfaceC50660OcE) AbstractC165607oQ.A0H((HT4) ((InterfaceC50661OcF) obj), C46023LoC.class, -625337260, -7343189))).A0L(-82084163, C46022LoB.class, -261648119);
                Preconditions.checkNotNull(obj2);
                Object obj3 = (InterfaceC50658OcC) ((HT4) obj2).A0L(-184856909, C46021LoA.class, -1694752482);
                Preconditions.checkNotNull(obj3);
                interfaceC50826OeuA9h = (InterfaceC50826Oeu) AbstractC165607oQ.A0H((HT4) obj3, C46026LoF.class, -1226805072, 1238686771);
                Preconditions.checkNotNull(interfaceC50826OeuA9h);
                return AbstractC47404MhZ.A00(interfaceC50826OeuA9h);
            case 10:
                InterfaceC50762Ods interfaceC50762Ods = (InterfaceC50762Ods) obj;
                if (interfaceC50762Ods != null) {
                    return AbstractC47527Mjp.A00.apply(interfaceC50762Ods.A9f());
                }
                throw AnonymousClass001.A0T("api failed");
            case 11:
                return obj;
            default:
                return null;
        }
    }
}
