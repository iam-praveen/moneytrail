package com.praveen.moneytrail;

import java.util.List;

public record ImportReport(int imported, int rejected, List<String> problems) {}
