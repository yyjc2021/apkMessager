package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.bugreporter.core.debug.BugReportUploadStatus;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;

/* renamed from: X.OGc */
/* loaded from: classes9.dex */
public final class C50194OGc implements Comparator {

    /* renamed from: $t */
    public final int f3016$t;

    public C50194OGc(int i) {
        this.f3016$t = i;
    }

    public static List A00(Iterable iterable, int i) {
        return AbstractC12100Xa.A0s(iterable, new C50194OGc(i));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        Comparable comparableValueOf2;
        switch (this.f3016$t) {
            case 0:
            case 1:
                comparableValueOf = (Integer) ((Map.Entry) obj).getKey();
                comparableValueOf2 = (Integer) ((Map.Entry) obj2).getKey();
                break;
            case 2:
                comparableValueOf = ((NGV) obj).A04;
                comparableValueOf2 = ((NGV) obj2).A04;
                break;
            case 3:
                comparableValueOf = ((N38) obj).A01;
                comparableValueOf2 = ((N38) obj2).A01;
                break;
            case 4:
                return (((C47999Mrp) obj2).A00 > ((C47999Mrp) obj).A00 ? 1 : (((C47999Mrp) obj2).A00 == ((C47999Mrp) obj).A00 ? 0 : -1));
            case 5:
                CardDetails cardDetails = ((W3CCardDetail) obj2).A00;
                C24750yX.A0C(cardDetails);
                comparableValueOf = Boolean.valueOf(NQ7.A09(cardDetails));
                CardDetails cardDetails2 = ((W3CCardDetail) obj).A00;
                C24750yX.A0C(cardDetails2);
                comparableValueOf2 = Boolean.valueOf(NQ7.A09(cardDetails2));
                break;
            case 6:
                comparableValueOf = Integer.valueOf(AbstractC100254m8.A06(((ContactEntryModel) obj2).A00).values().size());
                comparableValueOf2 = Integer.valueOf(AbstractC100254m8.A06(((ContactEntryModel) obj).A00).values().size());
                break;
            case 7:
                comparableValueOf = Integer.valueOf(((MOR) ((C03R) obj2).second).A00);
                comparableValueOf2 = Integer.valueOf(((MOR) ((C03R) obj).second).A00);
                break;
            case 8:
                comparableValueOf = Long.valueOf(((BugReportUploadStatus) obj).wallTimeOfLastUpdateOfStatus);
                comparableValueOf2 = Long.valueOf(((BugReportUploadStatus) obj2).wallTimeOfLastUpdateOfStatus);
                break;
            case 9:
                return ((Integer) ((Map.Entry) obj2).getValue()).compareTo((Integer) ((Map.Entry) obj).getValue());
            case 10:
                O6B o6b = (O6B) ((Map.Entry) obj2).getValue();
                Long lValueOf = o6b != null ? Long.valueOf(o6b.width * o6b.height) : null;
                O6B o6b2 = (O6B) ((Map.Entry) obj).getValue();
                return C06B.A00(lValueOf, o6b2 != null ? Long.valueOf(o6b2.width * o6b2.height) : null);
            case 11:
                return ((Long) obj).compareTo((Long) obj2);
            case 12:
                if (obj == obj2) {
                    return 0;
                }
                EnumC275319x enumC275319x = EnumC275319x.A01;
                if (obj == enumC275319x) {
                    return -1;
                }
                return obj2 == enumC275319x ? 1 : 0;
            case 13:
                return obj.hashCode() - obj2.hashCode();
            case 14:
                comparableValueOf = ((MJG) obj2).startDate;
                comparableValueOf2 = ((MJG) obj).startDate;
                break;
            case 15:
                comparableValueOf = ((QuickPromotionDefinition.ContextualFilter.Type) obj).name();
                comparableValueOf2 = ((QuickPromotionDefinition.ContextualFilter.Type) obj2).name();
                break;
            case 16:
                comparableValueOf = Long.valueOf(((C119195jf) obj).A00.priority);
                comparableValueOf2 = Long.valueOf(((C119195jf) obj2).A00.priority);
                break;
            case 17:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int iCompareTo = ((Comparable) entry.getValue()).compareTo(entry2.getValue());
                int iCompareTo2 = ((Comparable) entry.getKey()).compareTo(entry2.getKey());
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                return 1;
            case 18:
                return -CronetEngine.Builder.compareVersions(((CronetProvider) obj).getVersion(), ((CronetProvider) obj2).getVersion());
            default:
                return 0;
        }
        return C06B.A00(comparableValueOf, comparableValueOf2);
    }
}
