package p000X;

import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;

/* loaded from: classes7.dex */
public final class FQO extends Exception {
    public final CreateCustomizableGroupParams groupParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FQO(CreateCustomizableGroupParams createCustomizableGroupParams, Exception exc, String str) {
        super(AbstractC10760Rg.A0x("Error: ", str, ". Inner Error: ", exc != null ? exc.getMessage() : null));
        C18P.A1J(str, createCustomizableGroupParams);
        this.groupParams = createCustomizableGroupParams;
    }
}
